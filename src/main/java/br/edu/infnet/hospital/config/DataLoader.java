package br.edu.infnet.hospital.config;

import br.edu.infnet.hospital.model.Medico;
import br.edu.infnet.hospital.model.Paciente;
import br.edu.infnet.hospital.repository.MedicoRepository;
import br.edu.infnet.hospital.repository.PacienteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

import java.time.LocalDate;

@Configuration
@Profile("!test")
public class DataLoader {

    @Bean
    CommandLineRunner carregarDadosIniciais(MedicoRepository medicoRepository, PacienteRepository pacienteRepository) {
        return args -> {
            if (medicoRepository.count() == 0) {
                Medico cardiologista = new Medico();
                cardiologista.setNome("Dr. Carlos Mendes");
                cardiologista.setCrm("CRM1001");
                cardiologista.setEspecialidade("Cardiologista");
                medicoRepository.save(cardiologista);

                Medico ortopedista = new Medico();
                ortopedista.setNome("Dra. Ana Rocha");
                ortopedista.setCrm("CRM1002");
                ortopedista.setEspecialidade("Ortopedista");
                medicoRepository.save(ortopedista);
            }

            if (pacienteRepository.count() == 0) {
                Paciente joao = new Paciente();
                joao.setNome("Joao Silva");
                joao.setCpf("12345678901");
                joao.setDataNascimento(LocalDate.of(1990, 5, 10));
                joao.setTelefone("(21) 99999-1111");
                pacienteRepository.save(joao);

                Paciente maria = new Paciente();
                maria.setNome("Maria Oliveira");
                maria.setCpf("98765432100");
                maria.setDataNascimento(LocalDate.of(1985, 8, 20));
                maria.setTelefone("(21) 99999-2222");
                pacienteRepository.save(maria);
            }
        };
    }
}
