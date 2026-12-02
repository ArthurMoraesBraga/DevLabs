package br.pucminas.matriculas.service;

import br.pucminas.matriculas.dto.*;
import br.pucminas.matriculas.model.*;

/**
 * Conversões entre entidades de domínio e DTOs. Centraliza o mapeamento para
 * manter os controllers e services enxutos. As senhas nunca são expostas.
 */
public final class Mapper {

    private Mapper() {
    }

    public static AlunoDTO toDTO(Aluno aluno) {
        String cursoId = aluno.getCurso() != null ? aluno.getCurso().getId() : null;
        String cursoNome = aluno.getCurso() != null ? aluno.getCurso().getNome() : null;
        return new AlunoDTO(
                aluno.getId(),
                aluno.getNome(),
                aluno.getLogin(),
                null, // nunca devolve a senha
                aluno.getMatricula(),
                cursoId,
                cursoNome
        );
    }

    public static ProfessorDTO toDTO(Professor professor) {
        return new ProfessorDTO(
                professor.getId(),
                professor.getNome(),
                professor.getLogin(),
                null
        );
    }

    public static CursoDTO toDTO(Curso curso) {
        return new CursoDTO(
                curso.getId(),
                curso.getNome(),
                curso.getCreditos(),
                curso.getDisciplinasIds()
        );
    }

    public static DisciplinaDTO toDTO(Disciplina d) {
        String professorId = d.getProfessor() != null ? d.getProfessor().getId() : null;
        String professorNome = d.getProfessor() != null ? d.getProfessor().getNome() : null;
        String cursoId = d.getCurso() != null ? d.getCurso().getId() : null;
        String cursoNome = d.getCurso() != null ? d.getCurso().getNome() : null;
        return new DisciplinaDTO(
                d.getId(),
                d.getCodigo(),
                d.getNome(),
                d.getCreditos(),
                d.getValor(),
                professorId,
                professorNome,
                cursoId,
                cursoNome,
                d.getSemestre(),
                d.getTipo() != null ? d.getTipo().name() : null,
                d.getStatus() != null ? d.getStatus().name() : null,
                d.getCapacidadeMaxima(),
                d.getMinimoAlunos(),
                d.getTotalMatriculados()
        );
    }

    public static MatriculaDTO toDTO(Matricula m) {
        return new MatriculaDTO(
                m.getId(),
                m.getAlunoId(),
                m.getAlunoNome(),
                m.getDisciplinaId(),
                m.getDisciplinaNome(),
                m.getDisciplinaCodigo(),
                m.getDisciplinaValor(),
                m.getSemestre(),
                m.getTipo() != null ? m.getTipo().name() : null,
                m.getStatus() != null ? m.getStatus().name() : null,
                m.getDataMatricula()
        );
    }

    public static CobrancaDTO toDTO(Cobranca c) {
        return new CobrancaDTO(
                c.getId(),
                c.getAlunoId(),
                c.getAlunoNome(),
                c.getSemestre(),
                c.getDisciplinas(),
                c.getValor(),
                c.getData()
        );
    }

    public static PeriodoMatriculaDTO toDTO(PeriodoMatricula p) {
        return new PeriodoMatriculaDTO(
                p.getId(),
                p.getSemestre(),
                p.getDataInicio(),
                p.getDataFim(),
                p.isEncerrado(),
                p.estaAberto()
        );
    }
}
