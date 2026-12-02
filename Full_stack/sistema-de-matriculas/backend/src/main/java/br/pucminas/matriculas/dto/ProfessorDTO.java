package br.pucminas.matriculas.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * DTO de criação/edição e resposta de professor. A senha é opcional na
 * edição (se vazia, mantém a atual) e nunca é devolvida nas respostas.
 */
public record ProfessorDTO(
        String id,
        @NotBlank(message = "O nome é obrigatório") String nome,
        @NotBlank(message = "O login é obrigatório") String login,
        String senha
) {
}
