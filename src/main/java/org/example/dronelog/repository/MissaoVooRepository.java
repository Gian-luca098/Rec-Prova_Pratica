package org.example.dronelog.repository;

import org.example.dronelog.model.MissaoVoo;
import org.example.dronelog.model.Piloto;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MissaoVooRepository extends JpaRepository<MissaoVoo, Long> {
    List<MissaoVoo> findByTitulo(String titulo);
    List<MissaoVoo> findByLocalOperacao(String localOperacao);

    // TODO: definir as consultas necessárias para acompanhamento das missões.
}
