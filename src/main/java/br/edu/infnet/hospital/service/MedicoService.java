package br.edu.infnet.hospital.service;

import br.edu.infnet.hospital.dto.MedicoAtendimentoDTO;
import br.edu.infnet.hospital.exception.RecursoNaoEncontradoException;
import br.edu.infnet.hospital.model.Medico;
import br.edu.infnet.hospital.repository.MedicoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class MedicoService {

    private final MedicoRepository medicoRepository;

    public Medico cadastrar(Medico medico) {
        return medicoRepository.save(medico);
    }

    public Medico buscarPorId(Long id) {
        return medicoRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Medico nao encontrado"));
    }

    public List<Medico> listar() {
        return medicoRepository.findAll();
    }

    public List<MedicoAtendimentoDTO> listarRankingConsultas() {
        return medicoRepository.listarMedicosPorQuantidadeDeConsultas();
    }
}
