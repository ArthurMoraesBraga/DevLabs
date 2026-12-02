package br.pucminas.matriculas.service;

import br.pucminas.matriculas.dto.LoginRequest;
import br.pucminas.matriculas.dto.LoginResponse;
import br.pucminas.matriculas.model.Usuario;
import br.pucminas.matriculas.repository.UsuarioRepository;
import br.pucminas.matriculas.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.stereotype.Service;

/**
 * Autenticação: valida login/senha (BCrypt) e emite o token JWT.
 */
@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final UsuarioRepository usuarioRepository;
    private final JwtService jwtService;

    public AuthService(AuthenticationManager authenticationManager,
                       UsuarioRepository usuarioRepository,
                       JwtService jwtService) {
        this.authenticationManager = authenticationManager;
        this.usuarioRepository = usuarioRepository;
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

        String token = jwtService.gerarToken(usuario);
        return new LoginResponse(
                token,
                usuario.getNome(),
                usuario.getPerfil().name(),
                usuario.getId()
        );
    }
}
