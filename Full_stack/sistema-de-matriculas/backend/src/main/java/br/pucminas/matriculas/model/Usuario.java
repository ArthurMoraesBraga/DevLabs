package br.pucminas.matriculas.model;

import br.pucminas.matriculas.model.enums.Perfil;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * Entidade base (abstrata) de todos os usuários do sistema.
 *
 * <p>Todos os subtipos ({@link Aluno}, {@link Professor}, {@link Secretaria})
 * são persistidos na mesma coleção {@code usuarios}. O Spring Data grava o
 * campo {@code _class} para distinguir o tipo concreto.</p>
 *
 * <p>A senha é sempre armazenada com hash BCrypt, nunca em texto puro.</p>
 */
@Document(collection = "usuarios")
public abstract class Usuario {

    @Id
    private String id;

    private String nome;

    /** Login/e-mail usado para autenticação. Único na coleção. */
    @Indexed(unique = true)
    private String login;

    /** Hash BCrypt da senha. */
    private String senha;

    private Perfil perfil;

    protected Usuario() {
    }

    protected Usuario(String nome, String login, String senha, Perfil perfil) {
        this.nome = nome;
        this.login = login;
        this.senha = senha;
        this.perfil = perfil;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public Perfil getPerfil() {
        return perfil;
    }

    public void setPerfil(Perfil perfil) {
        this.perfil = perfil;
    }
}
