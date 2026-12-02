package br.pucminas.matriculas.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

import java.util.List;

/** DTO de criação/edição e resposta de curso. */
public record CursoDTO(
        String id,
        @NotBlank(message = "O nome do curso é obrigatório") String nome,
        @Min(value = 1, message = "O curso deve ter pelo menos 1 crédito") int creditos,
        List<String> disciplinasIds
) {
}
