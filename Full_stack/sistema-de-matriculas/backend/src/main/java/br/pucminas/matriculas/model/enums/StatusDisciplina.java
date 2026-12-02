package br.pucminas.matriculas.model.enums;

/**
 * Situação de uma disciplina ao longo do ciclo de matrícula.
 *
 * <ul>
 *   <li>{@link #ABERTA} - aceitando matrículas (abaixo da capacidade máxima).</li>
 *   <li>{@link #LOTADA} - atingiu a capacidade máxima (60 alunos).</li>
 *   <li>{@link #ATIVA} - período encerrado e com pelo menos o mínimo de alunos.</li>
 *   <li>{@link #CANCELADA} - período encerrado com menos que o mínimo de alunos.</li>
 * </ul>
 */
public enum StatusDisciplina {
    ABERTA,
    LOTADA,
    ATIVA,
    CANCELADA
}
