package br.pucminas.matriculas.service;

import br.pucminas.matriculas.model.Aluno;
import br.pucminas.matriculas.model.Cobranca;
import br.pucminas.matriculas.model.Matricula;

import java.util.List;

/**
 * Contrato do sistema de cobranças (externo ao sistema de matrículas).
 *
 * <p>Quando o aluno confirma a matrícula do semestre, o sistema de matrículas
 * notifica o sistema de cobranças para que o aluno seja cobrado pelas
 * disciplinas daquele semestre.</p>
 */
public interface SistemaCobranca {

    /**
     * Notifica o sistema de cobranças sobre as disciplinas matriculadas pelo
     * aluno no semestre, gerando uma cobrança.
     *
     * @param aluno      aluno a ser cobrado
     * @param semestre   semestre de referência
     * @param matriculas matrículas ativas do semestre
     * @return a cobrança gerada
     */
    Cobranca notificar(Aluno aluno, String semestre, List<Matricula> matriculas);
}
