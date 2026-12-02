package br.pucminas.matriculas.service;

import br.pucminas.matriculas.dto.DashboardDTO;
import br.pucminas.matriculas.model.enums.Perfil;
import br.pucminas.matriculas.model.enums.StatusDisciplina;
import br.pucminas.matriculas.model.enums.StatusMatricula;
import br.pucminas.matriculas.repository.*;
import org.springframework.stereotype.Service;

/** Indicadores agregados para o painel da secretaria. */
@Service
public class DashboardService {

    private final UsuarioRepository usuarioRepository;
    private final DisciplinaRepository disciplinaRepository;
    private final CursoRepository cursoRepository;
    private final MatriculaRepository matriculaRepository;
    private final CobrancaRepository cobrancaRepository;

    public DashboardService(UsuarioRepository usuarioRepository,
                            DisciplinaRepository disciplinaRepository,
                            CursoRepository cursoRepository,
                            MatriculaRepository matriculaRepository,
                            CobrancaRepository cobrancaRepository) {
        this.usuarioRepository = usuarioRepository;
        this.disciplinaRepository = disciplinaRepository;
        this.cursoRepository = cursoRepository;
        this.matriculaRepository = matriculaRepository;
        this.cobrancaRepository = cobrancaRepository;
    }

    public DashboardDTO obter() {
        long totalAlunos = usuarioRepository.countByPerfil(Perfil.ALUNO);
        long totalProfessores = usuarioRepository.countByPerfil(Perfil.PROFESSOR);
        long totalDisciplinas = disciplinaRepository.count();
        long totalCursos = cursoRepository.count();
        long disciplinasLotadas = disciplinaRepository.findAll().stream()
                .filter(d -> d.getStatus() == StatusDisciplina.LOTADA)
                .count();
        long totalMatriculasAtivas = matriculaRepository.findAll().stream()
                .filter(m -> m.getStatus() == StatusMatricula.ATIVA)
                .count();
        long totalCobrancas = cobrancaRepository.count();

        return new DashboardDTO(
                totalAlunos,
                totalProfessores,
                totalDisciplinas,
                totalCursos,
                totalMatriculasAtivas,
                disciplinasLotadas,
                totalCobrancas
        );
    }
}
