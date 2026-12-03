package br.pucminas.matriculas.integration;

import java.time.LocalDate;

/**
 * Curso (turma) retornado pela API do Canvas, com apenas os campos que o
 * Sistema de Matrículas usa. Nenhuma nota ou dado pessoal é lido.
 *
 * @param id          id do curso no Canvas
 * @param nome        nome do curso no Canvas (campo {@code name})
 * @param estado      estado da matrícula usado na consulta: {@code active} ou {@code completed}
 * @param inicioTermo data de início do termo letivo no Canvas (pode ser {@code null})
 */
public record CursoCanvas(long id, String nome, String estado, LocalDate inicioTermo) {

    public static final String ATIVO = "active";
    public static final String CONCLUIDO = "completed";

    public boolean concluido() {
        return CONCLUIDO.equals(estado);
    }
}
