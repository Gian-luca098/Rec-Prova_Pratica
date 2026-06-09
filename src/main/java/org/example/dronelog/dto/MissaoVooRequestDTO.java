package org.example.dronelog.dto;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.example.dronelog.model.Drone;
import org.example.dronelog.model.Piloto;
import org.example.dronelog.model.StatusMissao;

import java.time.LocalDate;

public record MissaoVooRequestDTO(
        @NotNull (message = "titulo nao pode estar vazio")
        String titulo,

        @NotNull(message = "localOperacao nao pode estar vazia")
        String localOperacao,

        LocalDate dataPrevista,

        @NotBlank(message = "areaMapeadaKm2 nao pode estar vazia")
        Double areaMapeadaKm2,


        StatusMissao status,


        Piloto piloto,


        Drone drone

) {
}
