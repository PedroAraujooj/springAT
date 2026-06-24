package br.edu.infnet.hospital.service;

import br.edu.infnet.hospital.exception.RecursoNaoEncontradoException;
import br.edu.infnet.hospital.model.Paciente;
import br.edu.infnet.hospital.repository.PacienteRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PacienteServiceTest {

    @Mock
    private PacienteRepository pacienteRepository;

    @InjectMocks
    private PacienteService pacienteService;

    @Test
    void deveCadastrarPaciente() {
        Paciente paciente = criarPaciente();
        when(pacienteRepository.save(paciente)).thenReturn(paciente);

        Paciente resultado = pacienteService.cadastrar(paciente);

        assertEquals("Joao Silva", resultado.getNome());
        verify(pacienteRepository).save(paciente);
    }

    @Test
    void deveBuscarPacientePorId() {
        Paciente paciente = criarPaciente();
        when(pacienteRepository.findById(1L)).thenReturn(Optional.of(paciente));

        Paciente resultado = pacienteService.buscarPorId(1L);

        assertEquals("12345678901", resultado.getCpf());
        verify(pacienteRepository).findById(1L);
    }

    @Test
    void deveExcluirPaciente() {
        when(pacienteRepository.existsById(1L)).thenReturn(true);

        pacienteService.remover(1L);

        verify(pacienteRepository).deleteById(1L);
    }

    @Test
    void deveLancarExcecaoQuandoPacienteNaoExiste() {
        when(pacienteRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(RecursoNaoEncontradoException.class, () -> pacienteService.buscarPorId(99L));
    }

    private Paciente criarPaciente() {
        Paciente paciente = new Paciente();
        paciente.setId(1L);
        paciente.setNome("Joao Silva");
        paciente.setCpf("12345678901");
        paciente.setDataNascimento(LocalDate.of(1990, 5, 10));
        paciente.setTelefone("(21) 99999-1111");
        return paciente;
    }
}
