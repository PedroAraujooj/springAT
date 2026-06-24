package br.edu.infnet.hospital.dto;

public record MedicoAtendimentoDTO(
        Long id,
        String nome,
        String crm,
        String especialidade,
        Long totalConsultas
) {
}
