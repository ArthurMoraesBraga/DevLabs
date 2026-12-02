package br.pucminas.matriculas.service;

import br.pucminas.matriculas.dto.DisciplinaDTO;
import br.pucminas.matriculas.dto.PeriodoMatriculaDTO;
import br.pucminas.matriculas.exception.RecursoNaoEncontradoException;
import br.pucminas.matriculas.exception.RegraNegocioException;
import br.pucminas.matriculas.model.Disciplina;
import br.pucminas.matriculas.model.PeriodoMatricula;
import br.pucminas.matriculas.repository.DisciplinaRepository;
import br.pucminas.matriculas.repository.PeriodoMatriculaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Gerência dos períodos de matrícula e da ação de encerrar o período, que
 * ativa ou cancela cada disciplina conforme o mínimo de alunos.
 */
@Service
public class PeriodoMatriculaService {

    private final PeriodoMatriculaRepository periodoRepository;
    private final DisciplinaRepository disciplinaRepository;

    public PeriodoMatriculaService(PeriodoMatriculaRepository periodoRepository,
                                   DisciplinaRepository disciplinaRepository) {
        this.periodoRepository = periodoRepository;
        this.disciplinaRepository = disciplinaRepository;
    }

    public List<PeriodoMatriculaDTO> listar() {
        return periodoRepository.findAll().stream().map(Mapper::toDTO).toList();
    }

    public PeriodoMatricula buscarEntidade(String id) {
        return periodoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Período de matrícula não encontrado."));
    }

    public PeriodoMatricula buscarPorSemestre(String semestre) {
        return periodoRepository.findBySemestre(semestre)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Não há período de matrícula cadastrado para o semestre " + semestre + "."));
    }

    public PeriodoMatriculaDTO criar(PeriodoMatriculaDTO dto) {
        if (dto.dataFim().isBefore(dto.dataInicio())) {
            throw new RegraNegocioException("A data de fim não pode ser anterior à data de início.");
        }
        if (periodoRepository.findBySemestre(dto.semestre()).isPresent()) {
            throw new RegraNegocioException("Já existe um período para o semestre " + dto.semestre() + ".");
        }
        PeriodoMatricula periodo = new PeriodoMatricula(dto.semestre(), dto.dataInicio(), dto.dataFim());
        return Mapper.toDTO(periodoRepository.save(periodo));
    }

    public PeriodoMatriculaDTO atualizar(String id, PeriodoMatriculaDTO dto) {
        PeriodoMatricula periodo = buscarEntidade(id);
        if (dto.dataFim().isBefore(dto.dataInicio())) {
            throw new RegraNegocioException("A data de fim não pode ser anterior à data de início.");
        }
        periodo.setSemestre(dto.semestre());
        periodo.setDataInicio(dto.dataInicio());
        periodo.setDataFim(dto.dataFim());
        return Mapper.toDTO(periodoRepository.save(periodo));
    }

    public void excluir(String id) {
        PeriodoMatricula periodo = buscarEntidade(id);
        periodoRepository.delete(periodo);
    }

    /**
     * Encerra o período de matrículas de um semestre. Para cada disciplina do
     * semestre: com pelo menos {@code MINIMO_ALUNOS} fica ATIVA, senão CANCELADA.
     *
     * @return as disciplinas com seus status finais.
     */
    public List<DisciplinaDTO> encerrarPeriodo(String id) {
        PeriodoMatricula periodo = buscarEntidade(id);
        if (periodo.isEncerrado()) {
            throw new RegraNegocioException("Este período já foi encerrado.");
        }
        periodo.setEncerrado(true);
        periodoRepository.save(periodo);

        List<Disciplina> disciplinas = disciplinaRepository.findBySemestre(periodo.getSemestre());
        for (Disciplina d : disciplinas) {
            d.ativarOuCancelar();
        }
        disciplinaRepository.saveAll(disciplinas);

        return disciplinas.stream().map(Mapper::toDTO).toList();
    }
}
