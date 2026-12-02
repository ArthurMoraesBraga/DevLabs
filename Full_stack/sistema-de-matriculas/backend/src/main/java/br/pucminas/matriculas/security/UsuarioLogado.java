package br.pucminas.matriculas.security;

import br.pucminas.matriculas.model.Usuario;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

/**
 * Utilitário para obter o usuário autenticado no contexto de segurança.
 */
public final class UsuarioLogado {

    private UsuarioLogado() {
    }

    public static Usuario obter() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.getPrincipal() instanceof UsuarioAutenticado ua) {
            return ua.getUsuario();
        }
        throw new IllegalStateException("Nenhum usuário autenticado no contexto.");
    }

    public static String obterId() {
        return obter().getId();
    }
}
