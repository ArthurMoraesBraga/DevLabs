package br.pucminas.matriculas.repository;

import br.pucminas.matriculas.model.Usuario;
import br.pucminas.matriculas.model.enums.Perfil;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends MongoRepository<Usuario, String> {

    Optional<Usuario> findByLogin(String login);

    boolean existsByLogin(String login);

    List<Usuario> findByPerfil(Perfil perfil);

    long countByPerfil(Perfil perfil);
}
