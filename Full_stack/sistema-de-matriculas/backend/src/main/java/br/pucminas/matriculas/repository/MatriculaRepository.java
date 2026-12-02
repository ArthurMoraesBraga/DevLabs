package br.pucminas.matriculas.repository;

import br.pucminas.matriculas.model.Matricula;
import br.pucminas.matriculas.model.enums.StatusMatricula;
import br.pucminas.matriculas.model.enums.TipoMatricula;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface MatriculaRepository extends MongoRepository<Matricula, String> {

    List<Matricula> findByAlunoIdAndSemestre(String alunoId, String semestre);

    List<Matricula> findByAlunoIdAndSemestreAndStatus(String alunoId, String semestre, StatusMatricula status);

    List<Matricula> findByDisciplinaIdAndStatus(String disciplinaId, StatusMatricula status);

    List<Matricula> findBySemestreAndStatus(String semestre, StatusMatricula status);

    long countByDisciplinaIdAndStatus(String disciplinaId, StatusMatricula status);

    long countByAlunoIdAndSemestreAndTipoAndStatus(String alunoId, String semestre,
                                                    TipoMatricula tipo, StatusMatricula status);

    Optional<Matricula> findByAlunoIdAndDisciplinaIdAndSemestreAndStatus(
            String alunoId, String disciplinaId, String semestre, StatusMatricula status);

    boolean existsByAlunoIdAndDisciplinaIdAndSemestreAndStatus(
            String alunoId, String disciplinaId, String semestre, StatusMatricula status);
}
