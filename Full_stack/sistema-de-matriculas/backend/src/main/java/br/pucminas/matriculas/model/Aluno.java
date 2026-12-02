package br.pucminas.matriculas.model;

import br.pucminas.matriculas.model.enums.Perfil;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * Usuário com perfil de aluno.
 *
 * <p>Regras de domínio relacionadas (validadas no service):</p>
 * <ul>
 *   <li>Máximo de 4 disciplinas obrigatórias e 2 optativas por semestre.</li>
 *   <li>Não pode se matricular duas vezes na mesma disciplina no semestre.</li>
 * </ul>
 */
@Document(collection = "usuarios")
public class Aluno extends Usuario {

    /** Número de matrícula acadêmica do aluno. */
    private String matricula;

    /** Curso ao qual o aluno pertence. */
    @DBRef(lazy = true)
    private Curso curso;

    public Aluno() {
        super();
        setPerfil(Perfil.ALUNO);
    }

    public Aluno(String nome, String login, String senha, String matricula, Curso curso) {
        super(nome, login, senha, Perfil.ALUNO);
        this.matricula = matricula;
        this.curso = curso;
    }

    /**
     * Método de domínio: o aluno se matricula em uma disciplina.
     * A validação completa das regras (limites 4+2, período aberto, vagas,
     * duplicidade) é feita em {@code MatriculaService}; este método representa
     * a operação de domínio exposta no diagrama de classes.
     */
    public Matricula matricular(Disciplina disciplina, String semestre,
                                br.pucminas.matriculas.model.enums.TipoMatricula tipo) {
        return new Matricula(this, disciplina, semestre, tipo);
    }

    /**
     * Método de domínio: cancela uma matrícula do próprio aluno.
     */
    public void cancelarMatricula(Matricula matricula) {
        if (matricula != null && this.getId() != null
                && this.getId().equals(matricula.getAlunoId())) {
            matricula.cancelar();
        }
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public Curso getCurso() {
        return curso;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }
}
