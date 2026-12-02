package br.pucminas.matriculas.dto;

/** Resposta do login: token JWT, nome e perfil do usuário. */
public record LoginResponse(
        String token,
        String nome,
        String perfil,
        String usuarioId
) {
}
