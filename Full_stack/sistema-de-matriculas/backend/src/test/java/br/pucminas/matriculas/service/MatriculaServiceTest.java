package br.pucminas.matriculas.service;

import br.pucminas.matriculas.dto.CobrancaDTO;
import br.pucminas.matriculas.dto.MatriculaDTO;
import br.pucminas.matriculas.exception.RegraNegocioException;
import br.pucminas.matriculas.model.*;
import br.pucminas.matriculas.model.enums.StatusDisciplina;
import br.pucminas.matriculas.model.enums.StatusMatricula;
import br.pucminas.matriculas.model.enums.TipoMatricula;
import br.pucminas.matriculas.repository.AlunoRepository;
import br.pucminas.matriculas.repository.DisciplinaRepository;
import br.pucminas.matriculas.repository.MatriculaRepository;
import br.pucminas.matriculas.repository.PeriodoMatriculaRepository;
import org.junit.jupiter.api.BeforeEach;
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
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

/**
 * Testes unitários das regras de negócio de matrícula (seção 3 do enunciado).
 */
@ExtendWith(MockitoExtension.class)
class MatriculaServiceTest {

    @Mock
    private MatriculaRepository matriculaRepository;
    @Mock
    private DisciplinaRepository disciplinaRepository;
    @Mock
    private AlunoRepository alunoRepository;
    @Mock
    private PeriodoMatriculaRepository periodoRepository;
    @Mock
    private SistemaCobranca sistemaCobranca;

    @InjectMocks
    private MatriculaService service;

    private static final String SEMESTRE = "2026/2";
    private static final String ALUNO_ID = "aluno-1";

    private Aluno aluno;

    @BeforeEach
    void setUp() {
        aluno = new Aluno();
        aluno.setId(ALUNO_ID);
        aluno.setNome("Aluno Teste");
    }

    private Disciplina disciplina(String id, TipoMatricula tipo) {
        Disciplina d = new Disciplina("COD-" + id, "Disciplina " + id, 4, 800.0, SEMESTRE, tipo);
        d.setId(id);
        return d;
    }

    private void periodoAberto() {
        PeriodoMatricula periodo = new PeriodoMatricula(
                SEMESTRE, LocalDate.now().minusDays(1), LocalDate.now().plusDays(10));
        when(periodoRepository.findBySemestre(SEMESTRE)).thenReturn(Optional.of(periodo));
    }

    @Test
    @DisplayName("Matrícula bem-sucedida dentro de todas as regras")
    void deveMatricularComSucesso() {
        Disciplina d = disciplina("d1", TipoMatricula.OBRIGATORIA);
        when(alunoRepository.findById(ALUNO_ID)).thenReturn(Optional.of(aluno));
        when(disciplinaRepository.findById("d1")).thenReturn(Optional.of(d));
        periodoAberto();
        when(matriculaRepository.existsByAlunoIdAndDisciplinaIdAndSemestreAndStatus(
                anyString(), anyString(), anyString(), eq(StatusMatricula.ATIVA))).thenReturn(false);
        when(matriculaRepository.countByAlunoIdAndSemestreAndTipoAndStatus(
                anyString(), anyString(), eq(TipoMatricula.OBRIGATORIA), eq(StatusMatricula.ATIVA)))
                .thenReturn(0L);
        when(matriculaRepository.save(any(Matricula.class))).thenAnswer(inv -> inv.getArgument(0));

        MatriculaDTO dto = service.matricular(ALUNO_ID, "d1");

        assertThat(dto.disciplinaId()).isEqualTo("d1");
        assertThat(dto.status()).isEqualTo("ATIVA");
        verify(disciplinaRepository).save(d);
        assertThat(d.getTotalMatriculados()).isEqualTo(1);
    }

    @Test
    @DisplayName("Regra 3: bloqueia a 5ª disciplina obrigatória")
    void deveBloquearLimiteObrigatorias() {
        Disciplina d = disciplina("d1", TipoMatricula.OBRIGATORIA);
        when(alunoRepository.findById(ALUNO_ID)).thenReturn(Optional.of(aluno));
        when(disciplinaRepository.findById("d1")).thenReturn(Optional.of(d));
        periodoAberto();
        when(matriculaRepository.existsByAlunoIdAndDisciplinaIdAndSemestreAndStatus(
                anyString(), anyString(), anyString(), eq(StatusMatricula.ATIVA))).thenReturn(false);
        when(matriculaRepository.countByAlunoIdAndSemestreAndTipoAndStatus(
                anyString(), anyString(), eq(TipoMatricula.OBRIGATORIA), eq(StatusMatricula.ATIVA)))
                .thenReturn(4L);

        assertThatThrownBy(() -> service.matricular(ALUNO_ID, "d1"))
                .isInstanceOf(RegraNegocioException.class)
                .hasMessageContaining("4 disciplinas obrigatórias");
        verify(matriculaRepository, never()).save(any());
    }

    @Test
    @DisplayName("Regra 3: bloqueia a 3ª disciplina optativa")
    void deveBloquearLimiteOptativas() {
        Disciplina d = disciplina("d2", TipoMatricula.OPTATIVA);
        when(alunoRepository.findById(ALUNO_ID)).thenReturn(Optional.of(aluno));
        when(disciplinaRepository.findById("d2")).thenReturn(Optional.of(d));
        periodoAberto();
        when(matriculaRepository.existsByAlunoIdAndDisciplinaIdAndSemestreAndStatus(
                anyString(), anyString(), anyString(), eq(StatusMatricula.ATIVA))).thenReturn(false);
        when(matriculaRepository.countByAlunoIdAndSemestreAndTipoAndStatus(
                anyString(), anyString(), eq(TipoMatricula.OPTATIVA), eq(StatusMatricula.ATIVA)))
                .thenReturn(2L);

        assertThatThrownBy(() -> service.matricular(ALUNO_ID, "d2"))
                .isInstanceOf(RegraNegocioException.class)
                .hasMessageContaining("2 disciplinas optativas");
    }

    @Test
    @DisplayName("Regra 6: bloqueia matrícula em disciplina lotada (60 alunos)")
    void deveBloquearDisciplinaLotada() {
        Disciplina d = disciplina("d3", TipoMatricula.OBRIGATORIA);
        d.setTotalMatriculados(60);
        d.setStatus(StatusDisciplina.LOTADA);
        when(alunoRepository.findById(ALUNO_ID)).thenReturn(Optional.of(aluno));
        when(disciplinaRepository.findById("d3")).thenReturn(Optional.of(d));
        periodoAberto();
        when(matriculaRepository.existsByAlunoIdAndDisciplinaIdAndSemestreAndStatus(
                anyString(), anyString(), anyString(), eq(StatusMatricula.ATIVA))).thenReturn(false);

        assertThatThrownBy(() -> service.matricular(ALUNO_ID, "d3"))
                .isInstanceOf(RegraNegocioException.class)
                .hasMessageContaining("lotada");
    }

    @Test
    @DisplayName("Regra 6: a 60ª matrícula deixa a disciplina LOTADA")
    void deveLotarDisciplinaAoAtingir60() {
        Disciplina d = disciplina("d4", TipoMatricula.OBRIGATORIA);
        d.setTotalMatriculados(59);
        when(alunoRepository.findById(ALUNO_ID)).thenReturn(Optional.of(aluno));
        when(disciplinaRepository.findById("d4")).thenReturn(Optional.of(d));
        periodoAberto();
        when(matriculaRepository.existsByAlunoIdAndDisciplinaIdAndSemestreAndStatus(
                anyString(), anyString(), anyString(), eq(StatusMatricula.ATIVA))).thenReturn(false);
        when(matriculaRepository.countByAlunoIdAndSemestreAndTipoAndStatus(
                anyString(), anyString(), any(), eq(StatusMatricula.ATIVA))).thenReturn(0L);
        when(matriculaRepository.save(any(Matricula.class))).thenAnswer(inv -> inv.getArgument(0));

        service.matricular(ALUNO_ID, "d4");

        assertThat(d.getTotalMatriculados()).isEqualTo(60);
        assertThat(d.getStatus()).isEqualTo(StatusDisciplina.LOTADA);
    }

    @Test
    @DisplayName("Regra 4: bloqueia matrícula fora do período aberto")
    void deveBloquearForaDoPeriodo() {
        Disciplina d = disciplina("d5", TipoMatricula.OBRIGATORIA);
        when(alunoRepository.findById(ALUNO_ID)).thenReturn(Optional.of(aluno));
        when(disciplinaRepository.findById("d5")).thenReturn(Optional.of(d));
        PeriodoMatricula fechado = new PeriodoMatricula(
                SEMESTRE, LocalDate.now().minusMonths(2), LocalDate.now().minusMonths(1));
        when(periodoRepository.findBySemestre(SEMESTRE)).thenReturn(Optional.of(fechado));

        assertThatThrownBy(() -> service.matricular(ALUNO_ID, "d5"))
                .isInstanceOf(RegraNegocioException.class)
                .hasMessageContaining("período de matrícula está fechado");
    }

    @Test
    @DisplayName("Regra 11: bloqueia matrícula duplicada na mesma disciplina/semestre")
    void deveBloquearMatriculaDuplicada() {
        Disciplina d = disciplina("d6", TipoMatricula.OBRIGATORIA);
        when(alunoRepository.findById(ALUNO_ID)).thenReturn(Optional.of(aluno));
        when(disciplinaRepository.findById("d6")).thenReturn(Optional.of(d));
        periodoAberto();
        when(matriculaRepository.existsByAlunoIdAndDisciplinaIdAndSemestreAndStatus(
                anyString(), anyString(), anyString(), eq(StatusMatricula.ATIVA))).thenReturn(true);

        assertThatThrownBy(() -> service.matricular(ALUNO_ID, "d6"))
                .isInstanceOf(RegraNegocioException.class)
                .hasMessageContaining("já está matriculado");
    }

    @Test
    @DisplayName("Regra 8: confirmar matrícula notifica o sistema de cobranças")
    void deveNotificarCobrancaAoConfirmar() {
        Matricula m = new Matricula();
        m.setAlunoId(ALUNO_ID);
        m.setDisciplinaNome("Programação Web");
        m.setDisciplinaValor(850.0);
        m.setSemestre(SEMESTRE);
        when(alunoRepository.findById(ALUNO_ID)).thenReturn(Optional.of(aluno));
        when(matriculaRepository.findByAlunoIdAndSemestreAndStatus(
                ALUNO_ID, SEMESTRE, StatusMatricula.ATIVA)).thenReturn(List.of(m));
        Cobranca cobranca = new Cobranca(ALUNO_ID, "Aluno Teste", SEMESTRE,
                List.of("Programação Web"), 850.0);
        when(sistemaCobranca.notificar(eq(aluno), eq(SEMESTRE), anyList())).thenReturn(cobranca);

        CobrancaDTO dto = service.confirmarMatricula(ALUNO_ID, SEMESTRE);

        assertThat(dto.valor()).isEqualTo(850.0);
        assertThat(dto.disciplinas()).containsExactly("Programação Web");
        verify(sistemaCobranca).notificar(eq(aluno), eq(SEMESTRE), anyList());
    }

    @Test
    @DisplayName("Regra 8: confirmar sem matrículas ativas lança erro")
    void deveFalharConfirmarSemMatriculas() {
        when(alunoRepository.findById(ALUNO_ID)).thenReturn(Optional.of(aluno));
        when(matriculaRepository.findByAlunoIdAndSemestreAndStatus(
                ALUNO_ID, SEMESTRE, StatusMatricula.ATIVA)).thenReturn(List.of());

        assertThatThrownBy(() -> service.confirmarMatricula(ALUNO_ID, SEMESTRE))
                .isInstanceOf(RegraNegocioException.class)
                .hasMessageContaining("não possui matrículas ativas");
        verify(sistemaCobranca, never()).notificar(any(), anyString(), anyList());
    }
}
