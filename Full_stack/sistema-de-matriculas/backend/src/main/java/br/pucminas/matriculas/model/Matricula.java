package br.pucminas.matriculas.model;

import br.pucminas.matriculas.model.enums.StatusMatricula;
import br.pucminas.matriculas.model.enums.TipoMatricula;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

/**
 * Matrícula de um aluno em uma disciplina em um determinado semestre.
 *
 * <p>Os relacionamentos aluno/disciplina são mantidos por id, com alguns
 * campos denormalizados (nomes, código, valor) para facilitar a exibição e as
 * consultas sem necessidade de múltiplos joins.</p>
 */
@Document(collection = "matriculas")
public class Matricula {

    @Id
    private String id;

    private String alunoId;
    private String alunoNome;

    private String disciplinaId;
    private String disciplinaNome;
    private String disciplinaCodigo;
    private double disciplinaValor;

    private String semestre;

    private TipoMatricula tipo;

    private StatusMatricula status = StatusMatricula.ATIVA;

    private LocalDateTime dataMatricula = LocalDateTime.now();

    public Matricula() {
    }

    public Matricula(Aluno aluno, Disciplina disciplina, String semestre, TipoMatricula tipo) {
        this.alunoId = aluno.getId();
        this.alunoNome = aluno.getNome();
        this.disciplinaId = disciplina.getId();
        this.disciplinaNome = disciplina.getNome();
        this.disciplinaCodigo = disciplina.getCodigo();
        this.disciplinaValor = disciplina.getValor();
        this.semestre = semestre;
        this.tipo = tipo;
        this.status = StatusMatricula.ATIVA;
        this.dataMatricula = LocalDateTime.now();
    }

    /** Método de domínio: marca a matrícula como cancelada. */
    public void cancelar() {
        this.status = StatusMatricula.CANCELADA;
    }

    public boolean isAtiva() {
        return status == StatusMatricula.ATIVA;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getAlunoId() {
        return alunoId;
    }

    public void setAlunoId(String alunoId) {
        this.alunoId = alunoId;
    }

    public String getAlunoNome() {
        return alunoNome;
    }

    public void setAlunoNome(String alunoNome) {
        this.alunoNome = alunoNome;
    }

    public String getDisciplinaId() {
        return disciplinaId;
    }

    public void setDisciplinaId(String disciplinaId) {
        this.disciplinaId = disciplinaId;
    }

    public String getDisciplinaNome() {
        return disciplinaNome;
    }

    public void setDisciplinaNome(String disciplinaNome) {
        this.disciplinaNome = disciplinaNome;
    }

    public String getDisciplinaCodigo() {
        return disciplinaCodigo;
    }

    public void setDisciplinaCodigo(String disciplinaCodigo) {
        this.disciplinaCodigo = disciplinaCodigo;
    }

    public double getDisciplinaValor() {
        return disciplinaValor;
    }

    public void setDisciplinaValor(double disciplinaValor) {
        this.disciplinaValor = disciplinaValor;
    }

    public String getSemestre() {
        return semestre;
    }

    public void setSemestre(String semestre) {
        this.semestre = semestre;
    }

    public TipoMatricula getTipo() {
        return tipo;
    }

    public void setTipo(TipoMatricula tipo) {
        this.tipo = tipo;
    }

    public StatusMatricula getStatus() {
        return status;
    }

    public void setStatus(StatusMatricula status) {
        this.status = status;
    }

    public LocalDateTime getDataMatricula() {
        return dataMatricula;
    }

    public void setDataMatricula(LocalDateTime dataMatricula) {
        this.dataMatricula = dataMatricula;
    }
}
