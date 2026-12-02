package br.pucminas.matriculas.service;

import br.pucminas.matriculas.model.Aluno;
import br.pucminas.matriculas.model.Cobranca;
import br.pucminas.matriculas.model.Matricula;
import br.pucminas.matriculas.repository.CobrancaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Implementação simulada do sistema de cobranças. Em vez de chamar um serviço
 * externo real, grava uma {@link Cobranca} no MongoDB (aluno, semestre,
 * disciplinas, valor e data).
 */
@Service
public class SistemaCobrancaImpl implements SistemaCobranca {

    private final CobrancaRepository cobrancaRepository;

    public SistemaCobrancaImpl(CobrancaRepository cobrancaRepository) {
        this.cobrancaRepository = cobrancaRepository;
    }

    @Override
    public Cobranca notificar(Aluno aluno, String semestre, List<Matricula> matriculas) {
        List<String> disciplinas = matriculas.stream()
                .map(Matricula::getDisciplinaNome)
                .toList();

        double valorTotal = matriculas.stream()
                .mapToDouble(Matricula::getDisciplinaValor)
                .sum();

        Cobranca cobranca = new Cobranca(
                aluno.getId(),
                aluno.getNome(),
                semestre,
                disciplinas,
                valorTotal
        );

        return cobrancaRepository.save(cobranca);
    }
}
