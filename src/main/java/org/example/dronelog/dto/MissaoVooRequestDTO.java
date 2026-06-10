package org.example.dronelog.dto;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.example.dronelog.model.Drone;
import org.example.dronelog.model.Piloto;
import org.example.dronelog.model.StatusMissao;

import java.time.LocalDate;

public record MissaoVooRequestDTO(
        @NotBlank(message = "titulo nao pode estar vazia")
        String titulo,

        @NotBlank(message = "localOperacao nao pode estar vazia")
        String localOperacao,
        @FutureOrPresent(message = "A Data nao pode estar no passado")
        @NotNull(message = "dataPrevista nao pode estar vazia")
        LocalDate dataPrevista,

       @NotNull(message = "areaMapeadaKm2 nao pode estar vazia")
        Double areaMapeadaKm2,


        StatusMissao status,


        Piloto piloto,


        Drone drone

) {
}
