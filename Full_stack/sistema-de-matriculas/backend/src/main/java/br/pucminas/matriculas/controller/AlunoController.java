package br.pucminas.matriculas.controller;

import br.pucminas.matriculas.dto.CobrancaDTO;
import br.pucminas.matriculas.dto.DisciplinaDTO;
import br.pucminas.matriculas.dto.MatricularRequest;
import br.pucminas.matriculas.dto.MatriculaDTO;
import br.pucminas.matriculas.security.UsuarioLogado;
import br.pucminas.matriculas.service.CobrancaService;
import br.pucminas.matriculas.service.MatriculaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Endpoints exclusivos do perfil ALUNO: disciplinas disponíveis, matricular,
 * cancelar, confirmar matrícula (gera cobrança) e consultar cobranças.
 */
@RestController
@RequestMapping("/api/aluno")
public class AlunoController {

    private final MatriculaService matriculaService;
    private final CobrancaService cobrancaService;

    public AlunoController(MatriculaService matriculaService, CobrancaService cobrancaService) {
        this.matriculaService = matriculaService;
        this.cobrancaService = cobrancaService;
    }

    @GetMapping("/disciplinas")
    public List<DisciplinaDTO> disciplinasDisponiveis(@RequestParam String semestre) {
        return matriculaService.disciplinasDisponiveis(semestre);
    }

    @GetMapping("/matriculas")
    public List<MatriculaDTO> minhasMatriculas(@RequestParam String semestre) {
        return matriculaService.listarDoAluno(UsuarioLogado.obterId(), semestre);
    }

    @PostMapping("/matriculas")
    public ResponseEntity<MatriculaDTO> matricular(@Valid @RequestBody MatricularRequest request) {
        MatriculaDTO dto = matriculaService.matricular(UsuarioLogado.obterId(), request.disciplinaId());
        return ResponseEntity.status(HttpStatus.CREATED).body(dto);
    }

    @DeleteMapping("/matriculas/{matriculaId}")
    public MatriculaDTO cancelar(@PathVariable String matriculaId) {
        return matriculaService.cancelar(UsuarioLogado.obterId(), matriculaId);
    }

    @PostMapping("/matriculas/confirmar")
    public CobrancaDTO confirmar(@RequestParam String semestre) {
        return matriculaService.confirmarMatricula(UsuarioLogado.obterId(), semestre);
    }

    @GetMapping("/cobrancas")
    public List<CobrancaDTO> minhasCobrancas() {
        return cobrancaService.listarDoAluno(UsuarioLogado.obterId());
    }
}
