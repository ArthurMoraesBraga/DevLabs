package br.pucminas.matriculas.service;

import br.pucminas.matriculas.dto.DisciplinaDTO;
import br.pucminas.matriculas.exception.RegraNegocioException;
import br.pucminas.matriculas.model.Disciplina;
import br.pucminas.matriculas.model.PeriodoMatricula;
import br.pucminas.matriculas.model.enums.StatusDisciplina;
import br.pucminas.matriculas.model.enums.TipoMatricula;
import br.pucminas.matriculas.repository.DisciplinaRepository;
import br.pucminas.matriculas.repository.PeriodoMatriculaRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

/**
 * Testes da regra 7: ao encerrar o período, disciplina com pelo menos 3 alunos
 * fica ATIVA; com menos de 3, fica CANCELADA.
 */
@ExtendWith(MockitoExtension.class)
class PeriodoMatriculaServiceTest {

    @Mock
    private PeriodoMatriculaRepository periodoRepository;
    @Mock
    private DisciplinaRepository disciplinaRepository;

    @InjectMocks
    private PeriodoMatriculaService service;

    private static final String SEMESTRE = "2026/2";

    private Disciplina comMatriculados(String id, int total) {
        Disciplina d = new Disciplina("COD-" + id, "Disc " + id, 4, 800.0, SEMESTRE,
                TipoMatricula.OBRIGATORIA);
        d.setId(id);
        d.setTotalMatriculados(total);
        return d;
    }

    @Test
    @DisplayName("Encerrar período ativa disciplinas com >= 3 e cancela as demais")
    void deveAtivarOuCancelarDisciplinasAoEncerrar() {
        PeriodoMatricula periodo = new PeriodoMatricula(
                SEMESTRE, LocalDate.now().minusDays(5), LocalDate.now().plusDays(5));
        periodo.setId("p1");
        when(periodoRepository.findById("p1")).thenReturn(Optional.of(periodo));
        when(periodoRepository.save(any())).thenAnswer(inv -> inv.getArgument(0));

        Disciplina ativa = comMatriculados("d1", 3);     // exatamente o mínimo
        Disciplina cancelada = comMatriculados("d2", 2); // abaixo do mínimo
        Disciplina ativa2 = comMatriculados("d3", 10);
        when(disciplinaRepository.findBySemestre(SEMESTRE))
                .thenReturn(List.of(ativa, cancelada, ativa2));
        when(disciplinaRepository.saveAll(any())).thenAnswer(inv -> inv.getArgument(0));

        List<DisciplinaDTO> resultado = service.encerrarPeriodo("p1");

        assertThat(ativa.getStatus()).isEqualTo(StatusDisciplina.ATIVA);
        assertThat(ativa2.getStatus()).isEqualTo(StatusDisciplina.ATIVA);
        assertThat(cancelada.getStatus()).isEqualTo(StatusDisciplina.CANCELADA);
        assertThat(periodo.isEncerrado()).isTrue();
        assertThat(resultado).hasSize(3);
    }

    @Test
    @DisplayName("Encerrar período já encerrado lança erro")
    void deveFalharAoEncerrarPeriodoJaEncerrado() {
        PeriodoMatricula periodo = new PeriodoMatricula(
                SEMESTRE, LocalDate.now().minusDays(5), LocalDate.now().plusDays(5));
        periodo.setId("p1");
        periodo.setEncerrado(true);
        when(periodoRepository.findById("p1")).thenReturn(Optional.of(periodo));

        assertThatThrownBy(() -> service.encerrarPeriodo("p1"))
                .isInstanceOf(RegraNegocioException.class)
                .hasMessageContaining("já foi encerrado");
    }
}
