package br.pucminas.matriculas.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.ArrayList;
import java.util.List;

/**
 * Curso de graduação. Possui nome, número de créditos e é composto por
 * várias disciplinas (referenciadas por id).
 */
@Document(collection = "cursos")
public class Curso {

    @Id
    private String id;

    private String nome;

    /** Número total de créditos do curso. */
    private int creditos;

    /** Ids das disciplinas que compõem o curso. */
    private List<String> disciplinasIds = new ArrayList<>();

    public Curso() {
    }

    public Curso(String nome, int creditos) {
        this.nome = nome;
        this.creditos = creditos;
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

    public int getCreditos() {
        return creditos;
    }

    public void setCreditos(int creditos) {
        this.creditos = creditos;
    }

    public List<String> getDisciplinasIds() {
        return disciplinasIds;
    }

    public void setDisciplinasIds(List<String> disciplinasIds) {
        this.disciplinasIds = disciplinasIds;
    }
}
