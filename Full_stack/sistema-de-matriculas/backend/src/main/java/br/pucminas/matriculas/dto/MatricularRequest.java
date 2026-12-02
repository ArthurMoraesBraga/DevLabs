package br.pucminas.matriculas.dto;

import jakarta.validation.constraints.NotBlank;

/** Pedido de matrícula em uma disciplina. */
public record MatricularRequest(
        @NotBlank(message = "A disciplina é obrigatória") String disciplinaId
) {
}
