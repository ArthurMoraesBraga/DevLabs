package br.pucminas.matriculas.controller;

import br.pucminas.matriculas.dto.CursoDTO;
import br.pucminas.matriculas.dto.LoginRequest;
import br.pucminas.matriculas.dto.LoginResponse;
import br.pucminas.matriculas.dto.RegistroRequest;
import br.pucminas.matriculas.service.AuthService;
import br.pucminas.matriculas.service.CursoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/** Endpoints de autenticação (login, cadastro) — públicos. */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;
    private final CursoService cursoService;

    public AuthController(AuthService authService, CursoService cursoService) {
        this.authService = authService;
        this.cursoService = cursoService;
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    /** Auto-cadastro de aluno. Retorna o token já autenticado. */
    @PostMapping("/registrar")
    public ResponseEntity<LoginResponse> registrar(@Valid @RequestBody RegistroRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(authService.registrar(request));
    }

    /** Lista de cursos para preencher o formulário de cadastro (público). */
    @GetMapping("/cursos")
    public List<CursoDTO> cursosParaCadastro() {
        return cursoService.listar();
    }
}
