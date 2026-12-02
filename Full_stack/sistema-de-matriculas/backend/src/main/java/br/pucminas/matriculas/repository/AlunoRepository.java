package br.pucminas.matriculas.repository;

import br.pucminas.matriculas.model.Aluno;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface AlunoRepository extends MongoRepository<Aluno, String> {

    Optional<Aluno> findByLogin(String login);

    List<Aluno> findAllByOrderByNomeAsc();
}
