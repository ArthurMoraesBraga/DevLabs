package br.pucminas.matriculas.service;

import br.pucminas.matriculas.dto.AlunoDTO;
import br.pucminas.matriculas.exception.RecursoNaoEncontradoException;
import br.pucminas.matriculas.exception.RegraNegocioException;
import br.pucminas.matriculas.model.Aluno;
import br.pucminas.matriculas.model.Curso;
import br.pucminas.matriculas.repository.AlunoRepository;
import br.pucminas.matriculas.repository.CursoRepository;
import br.pucminas.matriculas.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

/** CRUD de alunos (mantido pela secretaria). */
@Service
public class AlunoCrudService {

    private final AlunoRepository alunoRepository;
    private final UsuarioRepository usuarioRepository;
    private final CursoRepository cursoRepository;
    private final PasswordEncoder passwordEncoder;

    public AlunoCrudService(AlunoRepository alunoRepository,
                            UsuarioRepository usuarioRepository,
                            CursoRepository cursoRepository,
                            PasswordEncoder passwordEncoder) {
        this.alunoRepository = alunoRepository;
        this.usuarioRepository = usuarioRepository;
        this.cursoRepository = cursoRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<AlunoDTO> listar() {
        return alunoRepository.findAllByOrderByNomeAsc().stream().map(Mapper::toDTO).toList();
    }

    public Aluno buscarEntidade(String id) {
        return alunoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Aluno não encontrado."));
    }

    public AlunoDTO buscar(String id) {
        return Mapper.toDTO(buscarEntidade(id));
    }

    public AlunoDTO criar(AlunoDTO dto) {
        if (dto.senha() == null || dto.senha().isBlank()) {
            throw new RegraNegocioException("A senha é obrigatória ao criar um aluno.");
        }
        if (usuarioRepository.existsByLogin(dto.login())) {
            throw new RegraNegocioException("Já existe um usuário com este login.");
        }
        Aluno aluno = new Aluno();
        aluno.setNome(dto.nome());
        aluno.setLogin(dto.login());
        aluno.setSenha(passwordEncoder.encode(dto.senha()));
        aluno.setMatricula(dto.matricula());
        aluno.setCurso(resolverCurso(dto.cursoId()));
        return Mapper.toDTO(alunoRepository.save(aluno));
    }

    public AlunoDTO atualizar(String id, AlunoDTO dto) {
        Aluno aluno = buscarEntidade(id);
        aluno.setNome(dto.nome());
        if (!aluno.getLogin().equals(dto.login()) && usuarioRepository.existsByLogin(dto.login())) {
            throw new RegraNegocioException("Já existe um usuário com este login.");
        }
        aluno.setLogin(dto.login());
        aluno.setMatricula(dto.matricula());
        aluno.setCurso(resolverCurso(dto.cursoId()));
        if (dto.senha() != null && !dto.senha().isBlank()) {
            aluno.setSenha(passwordEncoder.encode(dto.senha()));
        }
        return Mapper.toDTO(alunoRepository.save(aluno));
    }

    public void excluir(String id) {
        Aluno aluno = buscarEntidade(id);
        alunoRepository.delete(aluno);
    }

    private Curso resolverCurso(String cursoId) {
        if (cursoId == null || cursoId.isBlank()) {
            return null;
        }
        return cursoRepository.findById(cursoId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Curso informado não existe."));
    }
}
