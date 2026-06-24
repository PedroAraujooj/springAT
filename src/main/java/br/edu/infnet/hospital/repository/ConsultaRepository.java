package br.edu.infnet.hospital.repository;

import br.edu.infnet.hospital.model.Consulta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ConsultaRepository extends JpaRepository<Consulta, Long> {

    List<Consulta> findByMedicoId(Long medicoId);
}
