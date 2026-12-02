package br.pucminas.matriculas.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

/**
 * DTO de criação/edição e resposta de disciplina.
 *
 * <p>Os campos numéricos usam wrappers (Integer/Double) em vez de primitivos
 * para que a desserialização JSON aceite ausência/null sem estourar erro
 * (campos de resposta como status/vagas não são enviados no request).</p>
 */
public record DisciplinaDTO(
        String id,
        @NotBlank(message = "O código é obrigatório") String codigo,
        @NotBlank(message = "O nome é obrigatório") String nome,
        @NotNull(message = "Os créditos são obrigatórios")
        @Min(value = 1, message = "A disciplina deve ter pelo menos 1 crédito") Integer creditos,
        @NotNull(message = "O valor é obrigatório")
        @PositiveOrZero(message = "O valor não pode ser negativo") Double valor,
        String professorId,
        String professorNome,
        String cursoId,
        String cursoNome,
        @NotBlank(message = "O semestre é obrigatório") String semestre,
        @NotNull(message = "O tipo (OBRIGATORIA/OPTATIVA) é obrigatório") String tipo,
        String status,
        Integer capacidadeMaxima,
        Integer minimoAlunos,
        Integer totalMatriculados
) {
}
