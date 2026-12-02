package br.pucminas.matriculas.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

/** DTO de criação/edição e resposta de disciplina. */
public record DisciplinaDTO(
        String id,
        @NotBlank(message = "O código é obrigatório") String codigo,
        @NotBlank(message = "O nome é obrigatório") String nome,
        @Min(value = 1, message = "A disciplina deve ter pelo menos 1 crédito") int creditos,
        @PositiveOrZero(message = "O valor não pode ser negativo") double valor,
        String professorId,
        String professorNome,
        String cursoId,
        String cursoNome,
        @NotBlank(message = "O semestre é obrigatório") String semestre,
        @NotNull(message = "O tipo (OBRIGATORIA/OPTATIVA) é obrigatório") String tipo,
        String status,
        int capacidadeMaxima,
        int minimoAlunos,
        int totalMatriculados
) {
}
