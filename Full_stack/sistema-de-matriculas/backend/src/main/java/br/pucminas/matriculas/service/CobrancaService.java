package br.pucminas.matriculas.service;

import br.pucminas.matriculas.dto.CobrancaDTO;
import br.pucminas.matriculas.repository.CobrancaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/** Consulta das cobranças geradas. */
@Service
public class CobrancaService {

    private final CobrancaRepository cobrancaRepository;

    public CobrancaService(CobrancaRepository cobrancaRepository) {
        this.cobrancaRepository = cobrancaRepository;
    }

    public List<CobrancaDTO> listarTodas() {
        return cobrancaRepository.findAllByOrderByDataDesc().stream().map(Mapper::toDTO).toList();
    }

    public List<CobrancaDTO> listarDoAluno(String alunoId) {
        return cobrancaRepository.findByAlunoIdOrderByDataDesc(alunoId).stream().map(Mapper::toDTO).toList();
    }
}
