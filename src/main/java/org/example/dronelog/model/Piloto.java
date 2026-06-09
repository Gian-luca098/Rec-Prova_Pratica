package org.example.dronelog.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;
@Entity
@Getter
@Setter
//TODO: transformar em entidade e colocar métodos de acesso.
public class Piloto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPiloto;

    private String nome;

    private Long registroAnac;

    private String email;

    private Boolean ativo;

    // TODO: revisar a ligação com os registros que dependem deste piloto.

    @OneToMany(mappedBy = "piloto")
    private List<MissaoVoo> missoes = new ArrayList<>();

    public Piloto() {
    }
}
