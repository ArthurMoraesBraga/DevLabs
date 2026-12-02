package br.pucminas.matriculas.dto;

import jakarta.validation.constraints.NotBlank;

/** Dados de entrada do login. */
public record LoginRequest(
        @NotBlank(message = "O login é obrigatório") String login,
        @NotBlank(message = "A senha é obrigatória") String senha
) {
}
