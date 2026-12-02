package br.pucminas.matriculas.repository;

import br.pucminas.matriculas.model.Aluno;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.util.List;
import java.util.Optional;

public interface AlunoRepository extends MongoRepository<Aluno, String> {

    Optional<Aluno> findByLogin(String login);

    // Filtra explicitamente pelo perfil para não trazer professores/secretaria,
    // já que todos os usuários compartilham a coleção "usuarios".
    @Query(value = "{ 'perfil': 'ALUNO' }", sort = "{ 'nome': 1 }")
    List<Aluno> findAllByOrderByNomeAsc();
}
