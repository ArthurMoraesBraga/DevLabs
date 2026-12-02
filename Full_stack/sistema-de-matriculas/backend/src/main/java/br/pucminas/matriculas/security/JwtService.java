package br.pucminas.matriculas.security;

import br.pucminas.matriculas.model.Usuario;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

/**
 * Geração e validação de tokens JWT (stateless).
 */
@Service
public class JwtService {

    private final SecretKey chave;
    private final long expiracaoMs;

    public JwtService(
            @Value("${jwt.secret}") String segredo,
            @Value("${jwt.expiration-ms:86400000}") long expiracaoMs) {
        // Garante uma chave de pelo menos 256 bits para HS256.
        byte[] bytes = segredo.getBytes(StandardCharsets.UTF_8);
        this.chave = Keys.hmacShaKeyFor(bytes.length >= 32 ? bytes : padTo32(bytes));
        this.expiracaoMs = expiracaoMs;
    }

    private static byte[] padTo32(byte[] original) {
        byte[] result = new byte[32];
        System.arraycopy(original, 0, result, 0, Math.min(original.length, 32));
        return result;
    }

    /** Gera um token contendo o login (subject), o nome e o perfil. */
    public String gerarToken(Usuario usuario) {
        Date agora = new Date();
        Date expiracao = new Date(agora.getTime() + expiracaoMs);
        return Jwts.builder()
                .subject(usuario.getLogin())
                .claim("nome", usuario.getNome())
                .claim("perfil", usuario.getPerfil().name())
                .issuedAt(agora)
                .expiration(expiracao)
                .signWith(chave)
                .compact();
    }

    /** Extrai o login (subject) de um token válido. */
    public String extrairLogin(String token) {
        return parse(token).getSubject();
    }

    /** Valida a assinatura e a expiração do token. */
    public boolean tokenValido(String token) {
        try {
            parse(token);
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    private Claims parse(String token) {
        return Jwts.parser()
                .verifyWith(chave)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}
