package org.example.dronelog.repository;

import org.example.dronelog.model.MissaoVoo;
import org.example.dronelog.model.Piloto;
import org.example.dronelog.model.StatusMissao;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

public interface MissaoVooRepository extends JpaRepository<MissaoVoo, Long> {
    List<MissaoVoo> findByLocalOperacao(String localOperacao);
    List<MissaoVoo> findByStatusMissao(StatusMissao status);
    List<MissaoVoo> findByStatusDataPrevista(LocalDate dataPrevista);
    // TODO: definir as consultas necessárias para acompanhamento das missões.
}
