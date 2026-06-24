package br.edu.infnet.hospital.controller;

import br.edu.infnet.hospital.model.Paciente;
import br.edu.infnet.hospital.repository.PacienteRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
class PacienteControllerIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Autowired
    private PacienteRepository pacienteRepository;

    @BeforeEach
    void limparBanco() {
        pacienteRepository.deleteAll();
    }

    @Test
    void deveCadastrarPacienteAtravesDaApi() throws Exception {
        Paciente paciente = criarPaciente("Joao Silva", "12345678901");

        mockMvc.perform(post("/pacientes")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(paciente)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").exists())
                .andExpect(jsonPath("$.nome").value("Joao Silva"))
                .andExpect(jsonPath("$.cpf").value("12345678901"));

        org.assertj.core.api.Assertions.assertThat(pacienteRepository.count()).isEqualTo(1);
    }

    @Test
    void deveBuscarPacienteCadastrado() throws Exception {
        Paciente salvo = pacienteRepository.save(criarPaciente("Maria Oliveira", "98765432100"));

        mockMvc.perform(get("/pacientes/{id}", salvo.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(salvo.getId()))
                .andExpect(jsonPath("$.nome").value("Maria Oliveira"))
                .andExpect(jsonPath("$.cpf").value("98765432100"));
    }

    @Test
    void deveListarTodosOsPacientes() throws Exception {
        pacienteRepository.save(criarPaciente("Joao Silva", "12345678901"));
        pacienteRepository.save(criarPaciente("Maria Oliveira", "98765432100"));

        mockMvc.perform(get("/pacientes"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$", hasSize(2)))
                .andExpect(jsonPath("$[0].id").exists())
                .andExpect(jsonPath("$[0].nome").exists());
    }

    @Test
    void deveExcluirPaciente() throws Exception {
        Paciente salvo = pacienteRepository.save(criarPaciente("Joao Silva", "12345678901"));

        mockMvc.perform(delete("/pacientes/{id}", salvo.getId()))
                .andExpect(status().isNoContent());

        org.assertj.core.api.Assertions.assertThat(pacienteRepository.existsById(salvo.getId())).isFalse();
    }

    private Paciente criarPaciente(String nome, String cpf) {
        Paciente paciente = new Paciente();
        paciente.setNome(nome);
        paciente.setCpf(cpf);
        paciente.setDataNascimento(LocalDate.of(1990, 5, 10));
        paciente.setTelefone("(21) 99999-1111");
        return paciente;
    }
}
