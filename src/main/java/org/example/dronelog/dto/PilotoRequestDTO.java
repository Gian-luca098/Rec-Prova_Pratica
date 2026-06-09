package org.example.dronelog.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record PilotoRequestDTO(
        @NotNull(message = "nome nao pode estar vazio")
         String nome,
        @NotBlank(message = "areaMapeadaKm2 nao pode estar vazia")
         Long registroAnac,
        @NotNull (message = "email nao pode estar vazio")
         String email,

         Boolean ativo

) {
}
