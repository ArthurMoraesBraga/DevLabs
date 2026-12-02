package br.pucminas.matriculas.service;

import br.pucminas.matriculas.dto.CobrancaDTO;
import br.pucminas.matriculas.dto.DisciplinaDTO;
import br.pucminas.matriculas.dto.MatriculaDTO;
import br.pucminas.matriculas.exception.RecursoNaoEncontradoException;
import br.pucminas.matriculas.exception.RegraNegocioException;
import br.pucminas.matriculas.model.*;
import br.pucminas.matriculas.model.enums.StatusDisciplina;
import br.pucminas.matriculas.model.enums.StatusMatricula;
import br.pucminas.matriculas.model.enums.TipoMatricula;
import br.pucminas.matriculas.repository.AlunoRepository;
import br.pucminas.matriculas.repository.DisciplinaRepository;
import br.pucminas.matriculas.repository.MatriculaRepository;
import br.pucminas.matriculas.repository.PeriodoMatriculaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Regras de matrícula do aluno. Todas as validações de negócio ficam aqui
 * (não apenas no front):
 *
 * <ul>
 *   <li>Máximo de 4 obrigatórias e 2 optativas por semestre (regra 3).</li>
 *   <li>Só dentro de período aberto (regra 4 e 5).</li>
 *   <li>Máximo de 60 alunos por disciplina; ao atingir, fica LOTADA (regra 6).</li>
 *   <li>Não pode matricular duas vezes na mesma disciplina no semestre (regra 11).</li>
 *   <li>Ao confirmar, notifica o sistema de cobranças (regra 8).</li>
 * </ul>
 */
@Service
public class MatriculaService {

    public static final int MAX_OBRIGATORIAS = 4;
    public static final int MAX_OPTATIVAS = 2;

    private final MatriculaRepository matriculaRepository;
    private final DisciplinaRepository disciplinaRepository;
    private final AlunoRepository alunoRepository;
    private final PeriodoMatriculaRepository periodoRepository;
    private final SistemaCobranca sistemaCobranca;

    public MatriculaService(MatriculaRepository matriculaRepository,
                            DisciplinaRepository disciplinaRepository,
                            AlunoRepository alunoRepository,
                            PeriodoMatriculaRepository periodoRepository,
                            SistemaCobranca sistemaCobranca) {
        this.matriculaRepository = matriculaRepository;
        this.disciplinaRepository = disciplinaRepository;
        this.alunoRepository = alunoRepository;
        this.periodoRepository = periodoRepository;
        this.sistemaCobranca = sistemaCobranca;
    }

    /**
     * Matricula o aluno em uma disciplina, validando todas as regras de negócio.
     */
    public MatriculaDTO matricular(String alunoId, String disciplinaId) {
        Aluno aluno = alunoRepository.findById(alunoId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Aluno não encontrado."));
        Disciplina disciplina = disciplinaRepository.findById(disciplinaId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Disciplina não encontrada."));

        String semestre = disciplina.getSemestre();

        // Regra 4/5: período precisa estar aberto.
        garantirPeriodoAberto(semestre);

        // Regra 11: não pode matricular duas vezes na mesma disciplina/semestre.
        boolean jaMatriculado = matriculaRepository
                .existsByAlunoIdAndDisciplinaIdAndSemestreAndStatus(
                        alunoId, disciplinaId, semestre, StatusMatricula.ATIVA);
        if (jaMatriculado) {
            throw new RegraNegocioException("Você já está matriculado nesta disciplina neste semestre.");
        }

        // Regra 6: disciplina não pode estar lotada / sem vagas.
        if (disciplina.getStatus() == StatusDisciplina.LOTADA || !disciplina.verificarVagas()) {
            throw new RegraNegocioException(
                    "A disciplina está lotada (" + disciplina.getCapacidadeMaxima() + " alunos).");
        }
        if (disciplina.getStatus() == StatusDisciplina.CANCELADA) {
            throw new RegraNegocioException("A disciplina foi cancelada e não aceita matrículas.");
        }

        // Regra 3: limites de 4 obrigatórias e 2 optativas.
        TipoMatricula tipo = disciplina.getTipo();
        validarLimite(alunoId, semestre, tipo);

        // Cria a matrícula (método de domínio do aluno).
        Matricula matricula = aluno.matricular(disciplina, semestre, tipo);
        Matricula salva = matriculaRepository.save(matricula);

        // Atualiza o contador/estado da disciplina (pode virar LOTADA).
        disciplina.registrarMatricula();
        disciplinaRepository.save(disciplina);

        return Mapper.toDTO(salva);
    }

    /**
     * Cancela uma matrícula ativa do aluno (regra 5), dentro de período aberto.
     */
    public MatriculaDTO cancelar(String alunoId, String matriculaId) {
        Matricula matricula = matriculaRepository.findById(matriculaId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Matrícula não encontrada."));

        if (!matricula.getAlunoId().equals(alunoId)) {
            throw new RegraNegocioException("Esta matrícula não pertence a você.");
        }
        if (matricula.getStatus() == StatusMatricula.CANCELADA) {
            throw new RegraNegocioException("Esta matrícula já está cancelada.");
        }

        garantirPeriodoAberto(matricula.getSemestre());

        matricula.cancelar();
        matriculaRepository.save(matricula);

        disciplinaRepository.findById(matricula.getDisciplinaId()).ifPresent(d -> {
            d.removerMatricula();
            disciplinaRepository.save(d);
        });

        return Mapper.toDTO(matricula);
    }

    /**
     * Confirma a matrícula do semestre e notifica o sistema de cobranças
     * (regra 8). Gera uma cobrança com as disciplinas ativas do aluno.
     */
    public CobrancaDTO confirmarMatricula(String alunoId, String semestre) {
        Aluno aluno = alunoRepository.findById(alunoId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Aluno não encontrado."));

        List<Matricula> ativas = matriculaRepository
                .findByAlunoIdAndSemestreAndStatus(alunoId, semestre, StatusMatricula.ATIVA);

        if (ativas.isEmpty()) {
            throw new RegraNegocioException(
                    "Você não possui matrículas ativas neste semestre para confirmar.");
        }

        Cobranca cobranca = sistemaCobranca.notificar(aluno, semestre, ativas);
        return Mapper.toDTO(cobranca);
    }

    /** Lista as matrículas (ativas e canceladas) do aluno no semestre. */
    public List<MatriculaDTO> listarDoAluno(String alunoId, String semestre) {
        return matriculaRepository.findByAlunoIdAndSemestre(alunoId, semestre).stream()
                .map(Mapper::toDTO)
                .toList();
    }

    /** Disciplinas disponíveis para matrícula no semestre. */
    public List<DisciplinaDTO> disciplinasDisponiveis(String semestre) {
        return disciplinaRepository.findBySemestre(semestre).stream()
                .map(Mapper::toDTO)
                .toList();
    }

    // ----- Validações auxiliares -----

    private void garantirPeriodoAberto(String semestre) {
        PeriodoMatricula periodo = periodoRepository.findBySemestre(semestre)
                .orElseThrow(() -> new RegraNegocioException(
                        "Não há período de matrícula para o semestre " + semestre + "."));
        if (!periodo.estaAberto()) {
            throw new RegraNegocioException(
                    "O período de matrícula está fechado. Matrícula e cancelamento não são permitidos.");
        }
    }

    private void validarLimite(String alunoId, String semestre, TipoMatricula tipo) {
        long atuais = matriculaRepository.countByAlunoIdAndSemestreAndTipoAndStatus(
                alunoId, semestre, tipo, StatusMatricula.ATIVA);
        if (tipo == TipoMatricula.OBRIGATORIA && atuais >= MAX_OBRIGATORIAS) {
            throw new RegraNegocioException(
                    "Limite de " + MAX_OBRIGATORIAS + " disciplinas obrigatórias por semestre atingido.");
        }
        if (tipo == TipoMatricula.OPTATIVA && atuais >= MAX_OPTATIVAS) {
            throw new RegraNegocioException(
                    "Limite de " + MAX_OPTATIVAS + " disciplinas optativas por semestre atingido.");
        }
    }
}
