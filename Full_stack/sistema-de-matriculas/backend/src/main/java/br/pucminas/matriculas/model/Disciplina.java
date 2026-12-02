package br.pucminas.matriculas.model;

import br.pucminas.matriculas.model.enums.StatusDisciplina;
import br.pucminas.matriculas.model.enums.TipoMatricula;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.DBRef;
import org.springframework.data.mongodb.core.mapping.Document;

/**
 * Disciplina ofertada em um semestre.
 *
 * <p>Regras de domínio:</p>
 * <ul>
 *   <li>Capacidade máxima de 60 alunos; ao atingir, fica {@code LOTADA}.</li>
 *   <li>Ao encerrar o período: com pelo menos 3 alunos fica {@code ATIVA},
 *       senão fica {@code CANCELADA}.</li>
 * </ul>
 */
@Document(collection = "disciplinas")
public class Disciplina {

    /** Capacidade máxima de alunos por disciplina. */
    public static final int CAPACIDADE_MAXIMA = 60;

    /** Mínimo de alunos para a disciplina ser ativada ao encerrar o período. */
    public static final int MINIMO_ALUNOS = 3;

    @Id
    private String id;

    private String codigo;

    private String nome;

    private int creditos;

    /** Valor cobrado pela disciplina (usado pelo sistema de cobranças). */
    private double valor;

    @DBRef(lazy = true)
    private Professor professor;

    @DBRef(lazy = true)
    private Curso curso;

    private String semestre;

    private TipoMatricula tipo;

    private StatusDisciplina status = StatusDisciplina.ABERTA;

    private final int capacidadeMaxima = CAPACIDADE_MAXIMA;

    private final int minimoAlunos = MINIMO_ALUNOS;

    /** Quantidade atual de alunos matriculados (matrículas ativas). */
    private int totalMatriculados = 0;

    public Disciplina() {
    }

    public Disciplina(String codigo, String nome, int creditos, double valor,
                      String semestre, TipoMatricula tipo) {
        this.codigo = codigo;
        this.nome = nome;
        this.creditos = creditos;
        this.valor = valor;
        this.semestre = semestre;
        this.tipo = tipo;
    }

    /**
     * Método de domínio: verifica se ainda há vagas (abaixo da capacidade máxima).
     *
     * @return {@code true} se a disciplina ainda aceita matrículas.
     */
    public boolean verificarVagas() {
        return totalMatriculados < capacidadeMaxima;
    }

    /** Incrementa o contador e atualiza o status para LOTADA se atingir o máximo. */
    public void registrarMatricula() {
        totalMatriculados++;
        if (totalMatriculados >= capacidadeMaxima) {
            this.status = StatusDisciplina.LOTADA;
        }
    }

    /** Decrementa o contador (cancelamento) e reabre a disciplina se havia lotado. */
    public void removerMatricula() {
        if (totalMatriculados > 0) {
            totalMatriculados--;
        }
        if (status == StatusDisciplina.LOTADA && totalMatriculados < capacidadeMaxima) {
            this.status = StatusDisciplina.ABERTA;
        }
    }

    /**
     * Método de domínio: ao encerrar o período, define o status final da
     * disciplina com base no mínimo de alunos.
     *
     * @return o status resultante ({@code ATIVA} ou {@code CANCELADA}).
     */
    public StatusDisciplina ativarOuCancelar() {
        if (totalMatriculados >= minimoAlunos) {
            this.status = StatusDisciplina.ATIVA;
        } else {
            this.status = StatusDisciplina.CANCELADA;
        }
        return this.status;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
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

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }

    public Curso getCurso() {
        return curso;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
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

    public StatusDisciplina getStatus() {
        return status;
    }

    public void setStatus(StatusDisciplina status) {
        this.status = status;
    }

    public int getCapacidadeMaxima() {
        return capacidadeMaxima;
    }

    public int getMinimoAlunos() {
        return minimoAlunos;
    }

    public int getTotalMatriculados() {
        return totalMatriculados;
    }

    public void setTotalMatriculados(int totalMatriculados) {
        this.totalMatriculados = totalMatriculados;
    }
}
