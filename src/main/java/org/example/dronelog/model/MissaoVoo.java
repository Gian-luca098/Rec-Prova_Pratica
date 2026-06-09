package org.example.dronelog.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Setter
@Getter
public class MissaoVoo {

    //TODO: garantir integridade de PK para os registros da entidade.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idMissao;

    private String titulo;

    private String localOperacao;

    private LocalDate dataPrevista;

    private Double areaMapeadaKm2;

    @Enumerated(EnumType.STRING)
    private StatusMissao status;

    // TODO: relacionar corretamente com o responsável pela operação.
    @ManyToOne
    @JoinColumn(name = "FK_missao_piloto")
    private Piloto piloto;


    @ManyToOne
    @JoinColumn(name = "FK_missao_drone")
    private Drone drone;
    // TODO: relacionar corretamente com o equipamento/drone utilizado.

    public MissaoVoo() {
    }


}
