package br.pucminas.matriculas.service;

import br.pucminas.matriculas.dto.DisciplinaDTO;
import br.pucminas.matriculas.exception.RecursoNaoEncontradoException;
import br.pucminas.matriculas.exception.RegraNegocioException;
import br.pucminas.matriculas.model.Curso;
import br.pucminas.matriculas.model.Disciplina;
import br.pucminas.matriculas.model.Professor;
import br.pucminas.matriculas.model.enums.StatusDisciplina;
import br.pucminas.matriculas.model.enums.TipoMatricula;
import br.pucminas.matriculas.repository.CursoRepository;
import br.pucminas.matriculas.repository.DisciplinaRepository;
import br.pucminas.matriculas.repository.ProfessorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/** CRUD de disciplinas (mantido pela secretaria). */
@Service
public class DisciplinaService {

    private final DisciplinaRepository disciplinaRepository;
    private final ProfessorRepository professorRepository;
    private final CursoRepository cursoRepository;

    public DisciplinaService(DisciplinaRepository disciplinaRepository,
                             ProfessorRepository professorRepository,
                             CursoRepository cursoRepository) {
        this.disciplinaRepository = disciplinaRepository;
        this.professorRepository = professorRepository;
        this.cursoRepository = cursoRepository;
    }

    public List<DisciplinaDTO> listar() {
        return disciplinaRepository.findAll().stream().map(Mapper::toDTO).toList();
    }

    public List<DisciplinaDTO> listarPorSemestre(String semestre) {
        return disciplinaRepository.findBySemestre(semestre).stream().map(Mapper::toDTO).toList();
    }

    public Disciplina buscarEntidade(String id) {
        return disciplinaRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Disciplina não encontrada."));
    }

    public DisciplinaDTO buscar(String id) {
        return Mapper.toDTO(buscarEntidade(id));
    }

    public DisciplinaDTO criar(DisciplinaDTO dto) {
        Disciplina d = new Disciplina();
        aplicar(d, dto);
        d.setStatus(StatusDisciplina.ABERTA);
        return Mapper.toDTO(disciplinaRepository.save(d));
    }

    public DisciplinaDTO atualizar(String id, DisciplinaDTO dto) {
        Disciplina d = buscarEntidade(id);
        aplicar(d, dto);
        if (dto.status() != null && !dto.status().isBlank()) {
            d.setStatus(StatusDisciplina.valueOf(dto.status()));
        }
        return Mapper.toDTO(disciplinaRepository.save(d));
    }

    public void excluir(String id) {
        Disciplina d = buscarEntidade(id);
        disciplinaRepository.delete(d);
    }

    private void aplicar(Disciplina d, DisciplinaDTO dto) {
        d.setCodigo(dto.codigo());
        d.setNome(dto.nome());
        d.setCreditos(dto.creditos());
        d.setValor(dto.valor());
        d.setSemestre(dto.semestre());
        d.setTipo(parseTipo(dto.tipo()));
        d.setProfessor(resolverProfessor(dto.professorId()));
        d.setCurso(resolverCurso(dto.cursoId()));
    }

    private TipoMatricula parseTipo(String tipo) {
        try {
            return TipoMatricula.valueOf(tipo);
        } catch (IllegalArgumentException | NullPointerException e) {
            throw new RegraNegocioException("Tipo de disciplina inválido. Use OBRIGATORIA ou OPTATIVA.");
        }
    }

    private Professor resolverProfessor(String professorId) {
        if (professorId == null || professorId.isBlank()) {
            return null;
        }
        return professorRepository.findById(professorId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Professor informado não existe."));
    }

    private Curso resolverCurso(String cursoId) {
        if (cursoId == null || cursoId.isBlank()) {
            return null;
        }
        return cursoRepository.findById(cursoId)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Curso informado não existe."));
    }
}
