package br.pucminas.matriculas.repository;

import br.pucminas.matriculas.model.PeriodoMatricula;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface PeriodoMatriculaRepository extends MongoRepository<PeriodoMatricula, String> {

    Optional<PeriodoMatricula> findBySemestre(String semestre);
}
