package org.example.dronelog.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record PilotoRequestDTO(
        @NotBlank(message = "nome nao pode estar vazia")
         String nome,
        @NotNull(message = "areaMapeadaKm2 nao pode estar vazia")
         Long registroAnac,
        @NotBlank(message = "email nao pode estar vazia")
         String email,

         Boolean ativo

) {
}
