package org.example.dronelog.dto;


public record PilotoResponseDTO(
        Long idPiloto,
        String nome,
        Long registroAnac,
        String email,
        Boolean ativo
        //TODO: colocar atributos de resposta.
) {
}
