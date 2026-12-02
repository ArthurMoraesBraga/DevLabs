package br.pucminas.matriculas.repository;

import br.pucminas.matriculas.model.Curriculo;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface CurriculoRepository extends MongoRepository<Curriculo, String> {

    Optional<Curriculo> findBySemestreAndCursoId(String semestre, String cursoId);

    List<Curriculo> findBySemestre(String semestre);
}
