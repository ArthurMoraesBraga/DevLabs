package br.pucminas.matriculas.repository;

import br.pucminas.matriculas.model.Cobranca;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface CobrancaRepository extends MongoRepository<Cobranca, String> {

    List<Cobranca> findByAlunoIdOrderByDataDesc(String alunoId);

    List<Cobranca> findAllByOrderByDataDesc();
}
