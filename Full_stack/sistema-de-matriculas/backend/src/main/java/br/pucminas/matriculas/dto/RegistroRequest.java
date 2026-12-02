package br.pucminas.matriculas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Dados do auto-cadastro de aluno (tela pública de registro).
 * Apenas o perfil ALUNO pode se auto-cadastrar; professores e secretaria
 * são criados pela secretaria.
 */
public record RegistroRequest(
        @NotBlank(message = "O nome é obrigatório") String nome,
        @NotBlank(message = "O login é obrigatório") String login,
        @NotBlank(message = "A senha é obrigatória")
        @Size(min = 6, message = "A senha deve ter pelo menos 6 caracteres") String senha,
        @NotBlank(message = "A matrícula é obrigatória") String matricula,
        String cursoId
) {
}
