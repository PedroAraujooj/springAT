package br.edu.infnet.hospital.service;

import br.edu.infnet.hospital.dto.ConsultaRequestDTO;
import br.edu.infnet.hospital.model.Consulta;
import br.edu.infnet.hospital.model.Medico;
import br.edu.infnet.hospital.model.Paciente;
import br.edu.infnet.hospital.repository.ConsultaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ConsultaService {

    private final ConsultaRepository consultaRepository;
    private final PacienteService pacienteService;
    private final MedicoService medicoService;

    public Consulta cadastrar(ConsultaRequestDTO dto) {
        Paciente paciente = pacienteService.buscarPorId(dto.pacienteId());
        Medico medico = medicoService.buscarPorId(dto.medicoId());

        Consulta consulta = new Consulta();
        consulta.setDataConsulta(dto.dataConsulta());
        consulta.setObservacoes(dto.observacoes());
        consulta.setPaciente(paciente);
        consulta.setMedico(medico);

        return consultaRepository.save(consulta);
    }
}
