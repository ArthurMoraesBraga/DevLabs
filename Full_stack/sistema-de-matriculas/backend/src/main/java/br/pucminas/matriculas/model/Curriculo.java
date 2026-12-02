package br.pucminas.matriculas.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

/**
 * Currículo de um semestre: conjunto de disciplinas ofertadas para um curso
 * em um determinado semestre. Gerado pela secretaria.
 */
@Document(collection = "curriculos")
public class Curriculo {

    @Id
    private String id;

    private String semestre;

    private String cursoId;

    private String cursoNome;

    /** Ids das disciplinas ofertadas no semestre. */
    private List<String> disciplinasIds = new ArrayList<>();

    public Curriculo() {
    }

    public Curriculo(String semestre, Curso curso) {
        this.semestre = semestre;
        this.cursoId = curso.getId();
        this.cursoNome = curso.getNome();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getSemestre() {
        return semestre;
    }

    public void setSemestre(String semestre) {
        this.semestre = semestre;
    }

    public String getCursoId() {
        return cursoId;
    }

    public void setCursoId(String cursoId) {
        this.cursoId = cursoId;
    }

    public String getCursoNome() {
        return cursoNome;
    }

    public void setCursoNome(String cursoNome) {
        this.cursoNome = cursoNome;
    }

    public List<String> getDisciplinasIds() {
        return disciplinasIds;
    }

    public void setDisciplinasIds(List<String> disciplinasIds) {
        this.disciplinasIds = disciplinasIds;
    }
}
