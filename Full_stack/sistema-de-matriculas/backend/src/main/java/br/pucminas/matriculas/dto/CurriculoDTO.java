package br.pucminas.matriculas.dto;

import jakarta.validation.constraints.NotBlank;

import java.util.List;

/** DTO de geração/consulta de currículo do semestre. */
public record CurriculoDTO(
        String id,
        @NotBlank(message = "O semestre é obrigatório") String semestre,
        @NotBlank(message = "O curso é obrigatório") String cursoId,
        String cursoNome,
        List<String> disciplinasIds,
        List<DisciplinaDTO> disciplinas
) {
}
