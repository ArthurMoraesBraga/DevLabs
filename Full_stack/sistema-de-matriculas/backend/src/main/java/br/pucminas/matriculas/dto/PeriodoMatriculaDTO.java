package br.pucminas.matriculas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

/** DTO de criação/edição e resposta de período de matrícula. */
public record PeriodoMatriculaDTO(
        String id,
        @NotBlank(message = "O semestre é obrigatório") String semestre,
        @NotNull(message = "A data de início é obrigatória") LocalDate dataInicio,
        @NotNull(message = "A data de fim é obrigatória") LocalDate dataFim,
        boolean encerrado,
        boolean aberto
) {
}
