package br.pucminas.matriculas.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.util.List;

/** DTO de criação/edição e resposta de curso. */
public record CursoDTO(
        String id,
        @NotBlank(message = "O nome do curso é obrigatório") String nome,
        @NotNull(message = "Os créditos são obrigatórios")
        @Min(value = 1, message = "O curso deve ter pelo menos 1 crédito") Integer creditos,
        List<String> disciplinasIds
) {
}
