package br.pucminas.matriculas.service;

import br.pucminas.matriculas.dto.CursoDTO;
import br.pucminas.matriculas.exception.RecursoNaoEncontradoException;
import br.pucminas.matriculas.model.Curso;
import br.pucminas.matriculas.repository.CursoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/** CRUD de cursos (mantido pela secretaria). */
@Service
public class CursoService {

    private final CursoRepository cursoRepository;

    public CursoService(CursoRepository cursoRepository) {
        this.cursoRepository = cursoRepository;
    }

    public List<CursoDTO> listar() {
        return cursoRepository.findAll().stream().map(Mapper::toDTO).toList();
    }

    public CursoDTO buscar(String id) {
        return Mapper.toDTO(buscarEntidade(id));
    }

    public Curso buscarEntidade(String id) {
        return cursoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Curso não encontrado."));
    }

    public CursoDTO criar(CursoDTO dto) {
        Curso curso = new Curso(dto.nome(), dto.creditos());
        if (dto.disciplinasIds() != null) {
            curso.setDisciplinasIds(dto.disciplinasIds());
        }
        return Mapper.toDTO(cursoRepository.save(curso));
    }

    public CursoDTO atualizar(String id, CursoDTO dto) {
        Curso curso = buscarEntidade(id);
        curso.setNome(dto.nome());
        curso.setCreditos(dto.creditos());
        if (dto.disciplinasIds() != null) {
            curso.setDisciplinasIds(dto.disciplinasIds());
        }
        return Mapper.toDTO(cursoRepository.save(curso));
    }

    public void excluir(String id) {
        Curso curso = buscarEntidade(id);
        cursoRepository.delete(curso);
    }
}
