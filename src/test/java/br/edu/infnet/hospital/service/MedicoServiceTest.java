package br.edu.infnet.hospital.service;

import br.edu.infnet.hospital.model.Medico;
import br.edu.infnet.hospital.repository.MedicoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class MedicoServiceTest {

    @Mock
    private MedicoRepository medicoRepository;

    @InjectMocks
    private MedicoService medicoService;

    @Test
    void deveCadastrarMedico() {
        Medico medico = new Medico();
        medico.setId(1L);
        medico.setNome("Dr. Carlos Mendes");
        medico.setCrm("CRM1001");
        medico.setEspecialidade("Cardiologista");

        when(medicoRepository.save(medico)).thenReturn(medico);

        Medico resultado = medicoService.cadastrar(medico);

        assertEquals("Cardiologista", resultado.getEspecialidade());
        verify(medicoRepository).save(medico);
    }
}
