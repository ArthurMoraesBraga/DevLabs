package br.pucminas.matriculas.service;

import br.pucminas.matriculas.dto.LoginRequest;
import br.pucminas.matriculas.dto.LoginResponse;
import br.pucminas.matriculas.dto.RegistroRequest;
import br.pucminas.matriculas.exception.RecursoNaoEncontradoException;
import br.pucminas.matriculas.exception.RegraNegocioException;
import br.pucminas.matriculas.model.Aluno;
import br.pucminas.matriculas.model.Curso;
import br.pucminas.matriculas.model.Usuario;
import br.pucminas.matriculas.repository.AlunoRepository;
import br.pucminas.matriculas.repository.CursoRepository;
import br.pucminas.matriculas.repository.UsuarioRepository;
import br.pucminas.matriculas.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * Autenticação: valida login/senha (BCrypt), emite o token JWT e permite o
 * auto-cadastro de alunos.
 */
@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final UsuarioRepository usuarioRepository;
    private final AlunoRepository alunoRepository;
    private final CursoRepository cursoRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(AuthenticationManager authenticationManager,
                       UsuarioRepository usuarioRepository,
                       AlunoRepository alunoRepository,
                       CursoRepository cursoRepository,
                       PasswordEncoder passwordEncoder,
                       JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.usuarioRepository = usuarioRepository;
        this.alunoRepository = alunoRepository;
        this.cursoRepository = cursoRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public LoginResponse login(LoginRequest request) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.login(), request.senha()));
        } catch (Exception e) {
            throw new BadCredentialsException("Usuário ou senha inválidos.");
        }

        Usuario usuario = usuarioRepository.findByLogin(request.login())
                .orElseThrow(() -> new BadCredentialsException("Usuário ou senha inválidos."));

        return montarResposta(usuario);
    }

    /**
     * Auto-cadastro público de aluno. Após criar, já devolve o token para
     * autenticar o usuário recém-registrado (login automático).
     */
    public LoginResponse registrar(RegistroRequest request) {
        if (usuarioRepository.existsByLogin(request.login())) {
            throw new RegraNegocioException("Já existe um usuário com este login.");
        }

        Aluno aluno = new Aluno();
        aluno.setNome(request.nome());
        aluno.setLogin(request.login());
        aluno.setSenha(passwordEncoder.encode(request.senha()));
        aluno.setMatricula(request.matricula());
        aluno.setCurso(resolverCurso(request.cursoId()));

        Aluno salvo = alunoRepository.save(aluno);
        return montarResposta(salvo);
    }

    private Curso resolverCurso(String cursoId) {
        if (cursoId == null || cursoId.isBlank()) {
            return null;
        }
        return cursoRepository.findById(cursoId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Curso informado não existe."));
    }

    private LoginResponse montarResposta(Usuario usuario) {
        String token = jwtService.gerarToken(usuario);
        return new LoginResponse(
                token,
                usuario.getNome(),
                usuario.getPerfil().name(),
                usuario.getId()
        );
    }
}
