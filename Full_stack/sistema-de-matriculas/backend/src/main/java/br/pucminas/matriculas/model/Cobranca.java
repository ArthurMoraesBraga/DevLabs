package br.pucminas.matriculas.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Notificação de cobrança gerada quando o aluno confirma a matrícula do
 * semestre. Representa a mensagem enviada ao sistema de cobranças (simulado)
 * e persistida no MongoDB.
 *
 * <p>Corresponde ao conceito "CobrancaNotificacaoCobranca" descrito no
 * enunciado: guarda aluno, semestre, disciplinas, valor e data.</p>
 */
@Document(collection = "cobrancas")
public class Cobranca {

    @Id
    private String id;

    private String alunoId;

    private String alunoNome;

    private String semestre;

    /** Nomes das disciplinas cobradas no semestre. */
    private List<String> disciplinas = new ArrayList<>();

    /** Valor total da cobrança (soma dos valores das disciplinas). */
    private double valor;

    private LocalDateTime data = LocalDateTime.now();

    public Cobranca() {
    }

    public Cobranca(String alunoId, String alunoNome, String semestre,
                    List<String> disciplinas, double valor) {
        this.alunoId = alunoId;
        this.alunoNome = alunoNome;
        this.semestre = semestre;
        this.disciplinas = disciplinas;
        this.valor = valor;
        this.data = LocalDateTime.now();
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

    public String getSemestre() {
        return semestre;
    }

    public void setSemestre(String semestre) {
        this.semestre = semestre;
    }

    public List<String> getDisciplinas() {
        return disciplinas;
    }

    public void setDisciplinas(List<String> disciplinas) {
        this.disciplinas = disciplinas;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public LocalDateTime getData() {
        return data;
    }

    public void setData(LocalDateTime data) {
        this.data = data;
    }
}
