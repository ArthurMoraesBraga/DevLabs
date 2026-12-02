package br.pucminas.matriculas.controller;

import br.pucminas.matriculas.dto.DisciplinaDTO;
import br.pucminas.matriculas.dto.MatriculaDTO;
import br.pucminas.matriculas.security.UsuarioLogado;
import br.pucminas.matriculas.service.ProfessorService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Endpoints exclusivos do perfil PROFESSOR: ver as disciplinas que leciona e
 * os alunos matriculados em cada uma.
 */
@RestController
@RequestMapping("/api/professor")
public class ProfessorController {

    private final ProfessorService professorService;

    public ProfessorController(ProfessorService professorService) {
        this.professorService = professorService;
    }

    @GetMapping("/disciplinas")
    public List<DisciplinaDTO> minhasDisciplinas() {
        return professorService.minhasDisciplinas(UsuarioLogado.obterId());
    }

    @GetMapping("/disciplinas/{disciplinaId}/alunos")
    public List<MatriculaDTO> alunosDaDisciplina(@PathVariable String disciplinaId) {
        return professorService.consultarAlunos(UsuarioLogado.obterId(), disciplinaId);
    }
}
