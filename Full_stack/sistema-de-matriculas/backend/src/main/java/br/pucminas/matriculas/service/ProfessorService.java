package br.pucminas.matriculas.service;

import br.pucminas.matriculas.dto.DisciplinaDTO;
import br.pucminas.matriculas.dto.MatriculaDTO;
import br.pucminas.matriculas.dto.ProfessorDTO;
import br.pucminas.matriculas.exception.RecursoNaoEncontradoException;
import br.pucminas.matriculas.exception.RegraNegocioException;
import br.pucminas.matriculas.model.Professor;
import br.pucminas.matriculas.model.enums.StatusMatricula;
import br.pucminas.matriculas.repository.DisciplinaRepository;
import br.pucminas.matriculas.repository.MatriculaRepository;
import br.pucminas.matriculas.repository.ProfessorRepository;
import br.pucminas.matriculas.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * CRUD de professores (secretaria) e consultas do próprio professor
 * (disciplinas que leciona e alunos matriculados nelas).
 */
@Service
public class ProfessorService {

    private final ProfessorRepository professorRepository;
    private final UsuarioRepository usuarioRepository;
    private final DisciplinaRepository disciplinaRepository;
    private final MatriculaRepository matriculaRepository;
    private final PasswordEncoder passwordEncoder;

    public ProfessorService(ProfessorRepository professorRepository,
                            UsuarioRepository usuarioRepository,
                            DisciplinaRepository disciplinaRepository,
                            MatriculaRepository matriculaRepository,
                            PasswordEncoder passwordEncoder) {
        this.professorRepository = professorRepository;
        this.usuarioRepository = usuarioRepository;
        this.disciplinaRepository = disciplinaRepository;
        this.matriculaRepository = matriculaRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // ----- CRUD (secretaria) -----

    public List<ProfessorDTO> listar() {
        return professorRepository.findAllByOrderByNomeAsc().stream().map(Mapper::toDTO).toList();
    }

    public Professor buscarEntidade(String id) {
        return professorRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Professor não encontrado."));
    }

    public ProfessorDTO buscar(String id) {
        return Mapper.toDTO(buscarEntidade(id));
    }

    public ProfessorDTO criar(ProfessorDTO dto) {
        if (dto.senha() == null || dto.senha().isBlank()) {
            throw new RegraNegocioException("A senha é obrigatória ao criar um professor.");
        }
        if (usuarioRepository.existsByLogin(dto.login())) {
            throw new RegraNegocioException("Já existe um usuário com este login.");
        }
        Professor professor = new Professor(dto.nome(), dto.login(), passwordEncoder.encode(dto.senha()));
        return Mapper.toDTO(professorRepository.save(professor));
    }

    public ProfessorDTO atualizar(String id, ProfessorDTO dto) {
        Professor professor = buscarEntidade(id);
        professor.setNome(dto.nome());
        if (!professor.getLogin().equals(dto.login()) && usuarioRepository.existsByLogin(dto.login())) {
            throw new RegraNegocioException("Já existe um usuário com este login.");
        }
        professor.setLogin(dto.login());
        if (dto.senha() != null && !dto.senha().isBlank()) {
            professor.setSenha(passwordEncoder.encode(dto.senha()));
        }
        return Mapper.toDTO(professorRepository.save(professor));
    }

    public void excluir(String id) {
        Professor professor = buscarEntidade(id);
        professorRepository.delete(professor);
    }

    // ----- Consultas do professor logado -----

    /** Disciplinas que o professor leciona. */
    public List<DisciplinaDTO> minhasDisciplinas(String professorId) {
        return disciplinaRepository.findByProfessor_Id(professorId).stream()
                .map(Mapper::toDTO)
                .toList();
    }

    /**
     * Método de domínio {@code Professor.consultarAlunos()}: lista os alunos
     * matriculados (matrículas ativas) em uma disciplina do professor.
     */
    public List<MatriculaDTO> consultarAlunos(String professorId, String disciplinaId) {
        var disciplina = disciplinaRepository.findById(disciplinaId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Disciplina não encontrada."));
        if (disciplina.getProfessor() == null
                || !professorId.equals(disciplina.getProfessor().getId())) {
            throw new RegraNegocioException("Esta disciplina não é lecionada por você.");
        }
        return matriculaRepository
                .findByDisciplinaIdAndStatus(disciplinaId, StatusMatricula.ATIVA).stream()
                .map(Mapper::toDTO)
                .toList();
    }
}
