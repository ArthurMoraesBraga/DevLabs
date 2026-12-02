package br.pucminas.matriculas.service;

import br.pucminas.matriculas.model.Aluno;
import br.pucminas.matriculas.model.Cobranca;
import br.pucminas.matriculas.model.Matricula;
import br.pucminas.matriculas.model.enums.TipoMatricula;
import br.pucminas.matriculas.repository.CobrancaRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * Testa a simulação do sistema de cobranças (regra 8): soma dos valores e
 * persistência da notificação no MongoDB.
 */
@ExtendWith(MockitoExtension.class)
class SistemaCobrancaImplTest {

    @Mock
    private CobrancaRepository cobrancaRepository;

    @InjectMocks
    private SistemaCobrancaImpl sistemaCobranca;

    @Test
    @DisplayName("Notificar gera cobrança com soma dos valores e disciplinas")
    void deveGerarCobrancaComValorTotal() {
        Aluno aluno = new Aluno();
        aluno.setId("a1");
        aluno.setNome("Aluno Teste");

        Matricula m1 = new Matricula();
        m1.setDisciplinaNome("Programação Web");
        m1.setDisciplinaValor(850.0);
        Matricula m2 = new Matricula();
        m2.setDisciplinaNome("Banco de Dados");
        m2.setDisciplinaValor(650.0);

        when(cobrancaRepository.save(any(Cobranca.class))).thenAnswer(inv -> inv.getArgument(0));

        Cobranca cobranca = sistemaCobranca.notificar(aluno, "2026/2", List.of(m1, m2));

        ArgumentCaptor<Cobranca> captor = ArgumentCaptor.forClass(Cobranca.class);
        verify(cobrancaRepository).save(captor.capture());

        assertThat(cobranca.getValor()).isEqualTo(1500.0);
        assertThat(cobranca.getDisciplinas()).containsExactly("Programação Web", "Banco de Dados");
        assertThat(cobranca.getAlunoId()).isEqualTo("a1");
        assertThat(cobranca.getSemestre()).isEqualTo("2026/2");
        assertThat(captor.getValue().getData()).isNotNull();
    }

    @Test
    @DisplayName("Matrícula de domínio preenche dados denormalizados da disciplina")
    void matriculaDeDominio() {
        Aluno aluno = new Aluno();
        aluno.setId("a1");
        aluno.setNome("Aluno Teste");
        var disciplina = new br.pucminas.matriculas.model.Disciplina(
                "ESW001", "Programação Web", 4, 850.0, "2026/2", TipoMatricula.OBRIGATORIA);
        disciplina.setId("d1");

        Matricula m = aluno.matricular(disciplina, "2026/2", TipoMatricula.OBRIGATORIA);

        assertThat(m.getAlunoId()).isEqualTo("a1");
        assertThat(m.getDisciplinaCodigo()).isEqualTo("ESW001");
        assertThat(m.getDisciplinaValor()).isEqualTo(850.0);
        assertThat(m.isAtiva()).isTrue();
    }
}
