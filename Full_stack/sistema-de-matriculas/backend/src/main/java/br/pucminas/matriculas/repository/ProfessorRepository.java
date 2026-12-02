package br.pucminas.matriculas.repository;

import br.pucminas.matriculas.model.Professor;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.util.List;
import java.util.Optional;

public interface ProfessorRepository extends MongoRepository<Professor, String> {

    Optional<Professor> findByLogin(String login);

    // Filtra explicitamente pelo perfil para não trazer alunos/secretaria,
    // já que todos os usuários compartilham a coleção "usuarios".
    @Query(value = "{ 'perfil': 'PROFESSOR' }", sort = "{ 'nome': 1 }")
    List<Professor> findAllByOrderByNomeAsc();
}
