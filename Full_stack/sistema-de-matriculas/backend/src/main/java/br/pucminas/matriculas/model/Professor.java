package br.pucminas.matriculas.model;

import br.pucminas.matriculas.model.enums.Perfil;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

/**
 * Usuário com perfil de professor.
 *
 * <p>O professor leciona uma ou mais disciplinas e pode consultar os alunos
 * matriculados em cada uma delas.</p>
 */
@Document(collection = "usuarios")
public class Professor extends Usuario {

    /**
     * Ids das disciplinas que o professor leciona. Mantido por id para evitar
     * referência circular (Disciplina também referencia Professor).
     */
    private List<String> disciplinasIds = new ArrayList<>();

    public Professor() {
        super();
        setPerfil(Perfil.PROFESSOR);
    }

    public Professor(String nome, String login, String senha) {
        super(nome, login, senha, Perfil.PROFESSOR);
    }

    /**
     * Método de domínio: representa a consulta do professor aos alunos de uma
     * disciplina. A busca efetiva é feita em {@code ProfessorService}; aqui
     * apenas confirma que a disciplina pertence ao professor.
     */
    public boolean leciona(String disciplinaId) {
        return disciplinasIds.contains(disciplinaId);
    }

    public List<String> getDisciplinasIds() {
        return disciplinasIds;
    }

    public void setDisciplinasIds(List<String> disciplinasIds) {
        this.disciplinasIds = disciplinasIds;
    }
}
