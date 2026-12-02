package br.pucminas.matriculas.dto;

import java.time.LocalDateTime;

/** DTO de resposta de matrícula. */
public record MatriculaDTO(
        String id,
        String alunoId,
        String alunoNome,
        String disciplinaId,
        String disciplinaNome,
        String disciplinaCodigo,
        double disciplinaValor,
        String semestre,
        String tipo,
        String status,
        LocalDateTime dataMatricula
) {
}
