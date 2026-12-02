package br.pucminas.matriculas.model;

import br.pucminas.matriculas.model.enums.Perfil;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * Usuário com perfil de secretaria. Responsável por manter o cadastro
 * (CRUD de cursos, disciplinas, professores e alunos), gerar o currículo
 * de cada semestre e gerenciar os períodos de matrícula.
 */
@Document(collection = "usuarios")
public class Secretaria extends Usuario {

    public Secretaria() {
        super();
        setPerfil(Perfil.SECRETARIA);
    }

    public Secretaria(String nome, String login, String senha) {
        super(nome, login, senha, Perfil.SECRETARIA);
    }
}
