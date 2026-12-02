package br.pucminas.matriculas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

/**
 * Dados do auto-cadastro. O campo {@code perfil} define o tipo de usuário a
 * criar (ALUNO, PROFESSOR ou SECRETARIA). Se vier vazio, assume ALUNO.
 *
 * <p>Observação: permitir o auto-cadastro de qualquer perfil é intencional
 * aqui apenas para fins de teste do trabalho; em um sistema real, apenas a
 * secretaria criaria professores e outras secretarias.</p>
 */
public record RegistroRequest(
        @NotBlank(message = "O nome é obrigatório") String nome,
        @NotBlank(message = "O login é obrigatório") String login,
        @NotBlank(message = "A senha é obrigatória")
        @Size(min = 6, message = "A senha deve ter pelo menos 6 caracteres") String senha,
        String matricula,
        String cursoId,
        String perfil
) {
}
