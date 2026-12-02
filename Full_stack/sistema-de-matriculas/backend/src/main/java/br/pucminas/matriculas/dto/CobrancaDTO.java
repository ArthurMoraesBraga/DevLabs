package br.pucminas.matriculas.dto;

import java.time.LocalDateTime;
import java.util.List;

/** DTO de resposta de cobrança gerada. */
public record CobrancaDTO(
        String id,
        String alunoId,
        String alunoNome,
        String semestre,
        List<String> disciplinas,
        double valor,
        LocalDateTime data
) {
}
