package br.edu.infnet.hospital.repository;

import br.edu.infnet.hospital.model.Internacao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InternacaoRepository extends JpaRepository<Internacao, Long> {
}
