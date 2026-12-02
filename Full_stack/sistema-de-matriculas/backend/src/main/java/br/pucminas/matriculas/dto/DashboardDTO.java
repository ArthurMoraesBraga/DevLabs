package br.pucminas.matriculas.dto;

/** Indicadores do painel da secretaria. */
public record DashboardDTO(
        long totalAlunos,
        long totalProfessores,
        long totalDisciplinas,
        long totalCursos,
        long totalMatriculasAtivas,
        long disciplinasLotadas,
        long totalCobrancas
) {
}
