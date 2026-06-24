package br.edu.infnet.hospital.service;

import br.edu.infnet.hospital.exception.RecursoNaoEncontradoException;
import br.edu.infnet.hospital.model.Paciente;
import br.edu.infnet.hospital.repository.PacienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PacienteService {

    private final PacienteRepository pacienteRepository;

    public Paciente cadastrar(Paciente paciente) {
        return pacienteRepository.save(paciente);
    }

    public Paciente buscarPorId(Long id) {
        return pacienteRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Paciente nao encontrado"));
    }

    public List<Paciente> listar() {
        return pacienteRepository.findAll();
    }

    public void remover(Long id) {
        if (!pacienteRepository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Paciente nao encontrado");
        }
        pacienteRepository.deleteById(id);
    }
}
