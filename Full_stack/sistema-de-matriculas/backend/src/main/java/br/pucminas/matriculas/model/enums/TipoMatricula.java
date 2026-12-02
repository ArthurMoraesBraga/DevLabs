package br.pucminas.matriculas.model.enums;

/**
 * Tipo de matrícula do aluno em uma disciplina no semestre.
 *
 * <ul>
 *   <li>{@link #OBRIGATORIA} - 1ª opção, limite de 4 por semestre.</li>
 *   <li>{@link #OPTATIVA} - alternativa, limite de 2 por semestre.</li>
 * </ul>
 */
public enum TipoMatricula {
    OBRIGATORIA,
    OPTATIVA
}
