package br.pucminas.matriculas.service;

import br.pucminas.matriculas.dto.CurriculoDTO;
import br.pucminas.matriculas.exception.RecursoNaoEncontradoException;
import br.pucminas.matriculas.model.Curriculo;
import br.pucminas.matriculas.model.Curso;
import br.pucminas.matriculas.model.Disciplina;
import br.pucminas.matriculas.repository.CurriculoRepository;
import br.pucminas.matriculas.repository.CursoRepository;
import br.pucminas.matriculas.repository.DisciplinaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Geração e consulta do currículo do semestre (método de domínio
 * {@code Secretaria.gerarCurriculo()}).
 */
@Service
public class CurriculoService {

    private final CurriculoRepository curriculoRepository;
    private final CursoRepository cursoRepository;
    private final DisciplinaRepository disciplinaRepository;

    public CurriculoService(CurriculoRepository curriculoRepository,
                            CursoRepository cursoRepository,
                            DisciplinaRepository disciplinaRepository) {
        this.curriculoRepository = curriculoRepository;
        this.cursoRepository = cursoRepository;
        this.disciplinaRepository = disciplinaRepository;
    }

    /**
     * Gera (ou regenera) o currículo de um curso para um semestre, reunindo as
     * disciplinas daquele curso ofertadas no semestre.
     */
    public CurriculoDTO gerar(CurriculoDTO dto) {
        Curso curso = cursoRepository.findById(dto.cursoId())
                .orElseThrow(() -> new RecursoNaoEncontradoException("Curso não encontrado."));

        List<Disciplina> disciplinas = disciplinaRepository.findBySemestre(dto.semestre()).stream()
                .filter(d -> d.getCurso() != null && curso.getId().equals(d.getCurso().getId()))
                .toList();

        Curriculo curriculo = curriculoRepository
                .findBySemestreAndCursoId(dto.semestre(), curso.getId())
                .orElseGet(() -> new Curriculo(dto.semestre(), curso));

        curriculo.setCursoNome(curso.getNome());
        curriculo.setDisciplinasIds(disciplinas.stream().map(Disciplina::getId).toList());
        Curriculo salvo = curriculoRepository.save(curriculo);

        return montarDTO(salvo, disciplinas);
    }

    public CurriculoDTO consultar(String semestre, String cursoId) {
        Curriculo curriculo = curriculoRepository.findBySemestreAndCursoId(semestre, cursoId)
                .orElseThrow(() -> new RecursoNaoEncontradoException(
                        "Nenhum currículo gerado para este curso neste semestre."));
        List<Disciplina> disciplinas = disciplinaRepository.findAllById(curriculo.getDisciplinasIds());
        return montarDTO(curriculo, disciplinas);
    }

    public List<CurriculoDTO> listar() {
        return curriculoRepository.findAll().stream()
                .map(c -> montarDTO(c, disciplinaRepository.findAllById(c.getDisciplinasIds())))
                .toList();
    }

    private CurriculoDTO montarDTO(Curriculo c, List<Disciplina> disciplinas) {
        return new CurriculoDTO(
                c.getId(),
                c.getSemestre(),
                c.getCursoId(),
                c.getCursoNome(),
                c.getDisciplinasIds(),
                disciplinas.stream().map(Mapper::toDTO).toList()
        );
    }
}
