package org.example.dronelog.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DroneRequestDTO(
        @NotBlank(message = "identificador nao pode estar vazia")
        String identificador,
        @NotBlank(message = "modelo nao pode estar vazia")
        String modelo,
        @NotNull(message = "autonomiaMinutos nao pode estar vazia")
        Integer autonomiaMinutos,
        Boolean disponivel
) {
}
