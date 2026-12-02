package br.pucminas.matriculas.model.enums;

/**
 * Perfis de usuário do sistema. Cada perfil determina quais rotas o usuário
 * pode acessar (ver {@code SecurityConfig}).
 */
public enum Perfil {
    ALUNO,
    PROFESSOR,
    SECRETARIA
}
