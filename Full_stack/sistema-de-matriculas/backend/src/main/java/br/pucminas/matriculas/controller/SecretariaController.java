package br.pucminas.matriculas.controller;

import br.pucminas.matriculas.dto.*;
import br.pucminas.matriculas.service.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Endpoints exclusivos do perfil SECRETARIA: CRUD de cursos, disciplinas,
 * professores e alunos; períodos de matrícula; encerramento de período;
 * currículo; cobranças e indicadores.
 */
@RestController
@RequestMapping("/api/secretaria")
public class SecretariaController {

    private final DashboardService dashboardService;
    private final CursoService cursoService;
    private final DisciplinaService disciplinaService;
    private final ProfessorService professorService;
    private final AlunoCrudService alunoCrudService;
    private final PeriodoMatriculaService periodoService;
    private final CurriculoService curriculoService;
    private final CobrancaService cobrancaService;

    public SecretariaController(DashboardService dashboardService,
                                CursoService cursoService,
                                DisciplinaService disciplinaService,
                                ProfessorService professorService,
                                AlunoCrudService alunoCrudService,
                                PeriodoMatriculaService periodoService,
                                CurriculoService curriculoService,
                                CobrancaService cobrancaService) {
        this.dashboardService = dashboardService;
        this.cursoService = cursoService;
        this.disciplinaService = disciplinaService;
        this.professorService = professorService;
        this.alunoCrudService = alunoCrudService;
        this.periodoService = periodoService;
        this.curriculoService = curriculoService;
        this.cobrancaService = cobrancaService;
    }

    // ----- Dashboard -----

    @GetMapping("/dashboard")
    public DashboardDTO dashboard() {
        return dashboardService.obter();
    }

    // ----- Cursos -----

    @GetMapping("/cursos")
    public List<CursoDTO> listarCursos() {
        return cursoService.listar();
    }

    @PostMapping("/cursos")
    public ResponseEntity<CursoDTO> criarCurso(@Valid @RequestBody CursoDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(cursoService.criar(dto));
    }

    @PutMapping("/cursos/{id}")
    public CursoDTO atualizarCurso(@PathVariable String id, @Valid @RequestBody CursoDTO dto) {
        return cursoService.atualizar(id, dto);
    }

    @DeleteMapping("/cursos/{id}")
    public ResponseEntity<Void> excluirCurso(@PathVariable String id) {
        cursoService.excluir(id);
        return ResponseEntity.noContent().build();
    }

    // ----- Disciplinas -----

    @GetMapping("/disciplinas")
    public List<DisciplinaDTO> listarDisciplinas() {
        return disciplinaService.listar();
    }

    @PostMapping("/disciplinas")
    public ResponseEntity<DisciplinaDTO> criarDisciplina(@Valid @RequestBody DisciplinaDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(disciplinaService.criar(dto));
    }

    @PutMapping("/disciplinas/{id}")
    public DisciplinaDTO atualizarDisciplina(@PathVariable String id, @Valid @RequestBody DisciplinaDTO dto) {
        return disciplinaService.atualizar(id, dto);
    }

    @DeleteMapping("/disciplinas/{id}")
    public ResponseEntity<Void> excluirDisciplina(@PathVariable String id) {
        disciplinaService.excluir(id);
        return ResponseEntity.noContent().build();
    }

    // ----- Professores -----

    @GetMapping("/professores")
    public List<ProfessorDTO> listarProfessores() {
        return professorService.listar();
    }

    @PostMapping("/professores")
    public ResponseEntity<ProfessorDTO> criarProfessor(@Valid @RequestBody ProfessorDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(professorService.criar(dto));
    }

    @PutMapping("/professores/{id}")
    public ProfessorDTO atualizarProfessor(@PathVariable String id, @Valid @RequestBody ProfessorDTO dto) {
        return professorService.atualizar(id, dto);
    }

    @DeleteMapping("/professores/{id}")
    public ResponseEntity<Void> excluirProfessor(@PathVariable String id) {
        professorService.excluir(id);
        return ResponseEntity.noContent().build();
    }

    // ----- Alunos -----

    @GetMapping("/alunos")
    public List<AlunoDTO> listarAlunos() {
        return alunoCrudService.listar();
    }

    @PostMapping("/alunos")
    public ResponseEntity<AlunoDTO> criarAluno(@Valid @RequestBody AlunoDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(alunoCrudService.criar(dto));
    }

    @PutMapping("/alunos/{id}")
    public AlunoDTO atualizarAluno(@PathVariable String id, @Valid @RequestBody AlunoDTO dto) {
        return alunoCrudService.atualizar(id, dto);
    }

    @DeleteMapping("/alunos/{id}")
    public ResponseEntity<Void> excluirAluno(@PathVariable String id) {
        alunoCrudService.excluir(id);
        return ResponseEntity.noContent().build();
    }

    // ----- Períodos de matrícula -----

    @GetMapping("/periodos")
    public List<PeriodoMatriculaDTO> listarPeriodos() {
        return periodoService.listar();
    }

    @PostMapping("/periodos")
    public ResponseEntity<PeriodoMatriculaDTO> criarPeriodo(@Valid @RequestBody PeriodoMatriculaDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(periodoService.criar(dto));
    }

    @PutMapping("/periodos/{id}")
    public PeriodoMatriculaDTO atualizarPeriodo(@PathVariable String id,
                                                @Valid @RequestBody PeriodoMatriculaDTO dto) {
        return periodoService.atualizar(id, dto);
    }

    @DeleteMapping("/periodos/{id}")
    public ResponseEntity<Void> excluirPeriodo(@PathVariable String id) {
        periodoService.excluir(id);
        return ResponseEntity.noContent().build();
    }

    /** Encerra o período: ativa/cancela as disciplinas conforme o mínimo de alunos. */
    @PostMapping("/periodos/{id}/encerrar")
    public List<DisciplinaDTO> encerrarPeriodo(@PathVariable String id) {
        return periodoService.encerrarPeriodo(id);
    }

    // ----- Currículo -----

    @GetMapping("/curriculos")
    public List<CurriculoDTO> listarCurriculos() {
        return curriculoService.listar();
    }

    @PostMapping("/curriculos")
    public ResponseEntity<CurriculoDTO> gerarCurriculo(@Valid @RequestBody CurriculoDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(curriculoService.gerar(dto));
    }

    @GetMapping("/curriculos/{semestre}/{cursoId}")
    public CurriculoDTO consultarCurriculo(@PathVariable String semestre, @PathVariable String cursoId) {
        return curriculoService.consultar(semestre, cursoId);
    }

    // ----- Cobranças -----

    @GetMapping("/cobrancas")
    public List<CobrancaDTO> listarCobrancas() {
        return cobrancaService.listarTodas();
    }
}
