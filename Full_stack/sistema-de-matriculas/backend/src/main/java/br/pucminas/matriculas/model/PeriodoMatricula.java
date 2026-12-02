package br.pucminas.matriculas.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

/**
 * Período de matrícula de um semestre. Matrícula e cancelamento só podem ser
 * feitos enquanto o período estiver aberto (dentro das datas e não encerrado).
 */
@Document(collection = "periodos_matricula")
public class PeriodoMatricula {

    @Id
    private String id;

    private String semestre;

    private LocalDate dataInicio;

    private LocalDate dataFim;

    /** Indica se a secretaria encerrou o período manualmente. */
    private boolean encerrado = false;

    public PeriodoMatricula() {
    }

    public PeriodoMatricula(String semestre, LocalDate dataInicio, LocalDate dataFim) {
        this.semestre = semestre;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
    }

    /**
     * Método de domínio: o período está aberto se não foi encerrado e a data
     * atual está dentro do intervalo [dataInicio, dataFim].
     */
    public boolean estaAberto() {
        if (encerrado) {
            return false;
        }
        LocalDate hoje = LocalDate.now();
        return !hoje.isBefore(dataInicio) && !hoje.isAfter(dataFim);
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

    public LocalDate getDataInicio() {
        return dataInicio;
    }

    public void setDataInicio(LocalDate dataInicio) {
        this.dataInicio = dataInicio;
    }

    public LocalDate getDataFim() {
        return dataFim;
    }

    public void setDataFim(LocalDate dataFim) {
        this.dataFim = dataFim;
    }

    public boolean isEncerrado() {
        return encerrado;
    }

    public void setEncerrado(boolean encerrado) {
        this.encerrado = encerrado;
    }
}
