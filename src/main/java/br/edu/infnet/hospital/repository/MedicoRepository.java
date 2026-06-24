package br.edu.infnet.hospital.repository;

import br.edu.infnet.hospital.dto.MedicoAtendimentoDTO;
import br.edu.infnet.hospital.model.Medico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface MedicoRepository extends JpaRepository<Medico, Long> {

    @Query("""
            select new br.edu.infnet.hospital.dto.MedicoAtendimentoDTO(
                m.id,
                m.nome,
                m.crm,
                m.especialidade,
                count(c.id)
            )
            from Medico m
            left join m.consultas c
            group by m.id, m.nome, m.crm, m.especialidade
            order by count(c.id) desc
            """)
    List<MedicoAtendimentoDTO> listarMedicosPorQuantidadeDeConsultas();
}
