package org.example.dronelog.service;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import org.example.dronelog.dto.MissaoVooRequestDTO;
import org.example.dronelog.dto.MissaoVooResponseDTO;
import org.example.dronelog.exception.RecursoNaoEncontradoException;
import org.example.dronelog.model.Drone;
import org.example.dronelog.model.MissaoVoo;
import org.example.dronelog.model.Piloto;
import org.example.dronelog.model.StatusMissao;
import org.example.dronelog.repository.DroneRepository;
import org.example.dronelog.repository.MissaoVooRepository;
import org.example.dronelog.repository.PilotoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class MissaoVooService {

    private final MissaoVooRepository missaoVooRepository;
    private final PilotoRepository pilotoRepository;
    private final DroneRepository droneRepository;


    public MissaoVooService(MissaoVooRepository missaoVooRepository, PilotoRepository pilotoRepository, DroneRepository droneRepository) {
        this.missaoVooRepository = missaoVooRepository;
        this.pilotoRepository = pilotoRepository;
        this.droneRepository = droneRepository;
    }

    public List<MissaoVooResponseDTO> listar(StatusMissao status, String localOperacao, LocalDate dataPrevista ) {

        List<MissaoVoo> missaoVoos;
        missaoVoos = missaoVooRepository.findByLocalOperacao(localOperacao);
        missaoVoos = missaoVooRepository.findByStatusMissao(status);
        missaoVoos = missaoVooRepository.findByStatusDataPrevista(dataPrevista);

        return List.of();
    }

    public MissaoVooResponseDTO buscarPorId(Long id) {
        MissaoVoo missaoVoo = buscarMissao(id) ;
        return toResponse(missaoVoo);

    }

    public MissaoVooResponseDTO cadastrar(MissaoVooRequestDTO dto) {
        MissaoVoo missaoVoo = new MissaoVoo();
        missaoVoo.setTitulo(dto.titulo());
        missaoVoo.setLocalOperacao(dto.localOperacao());
        missaoVoo.setDataPrevista(dto.dataPrevista());
        missaoVoo.setAreaMapeadaKm2(dto.areaMapeadaKm2());
        missaoVoo.setStatus(dto.status());
        missaoVoo.setPiloto(dto.piloto());
        missaoVoo.setDrone(dto.drone());

        return toResponse(missaoVooRepository.save(missaoVoo));
    }

    public MissaoVooResponseDTO atualizar(Long id, MissaoVooRequestDTO dto) {
        MissaoVoo missaoVoo = buscarMissao(id);
        missaoVoo.setTitulo(dto.titulo());
        missaoVoo.setLocalOperacao(dto.localOperacao());
        missaoVoo.setDataPrevista(dto.dataPrevista());
        missaoVoo.setAreaMapeadaKm2(dto.areaMapeadaKm2());
        missaoVoo.setStatus(dto.status());
        missaoVoo.setPiloto(dto.piloto());
        missaoVoo.setDrone(dto.drone());

        return toResponse(missaoVooRepository.save(missaoVoo));
    }

    public void deletar(Long id) {

        MissaoVoo missaoVoo = buscarMissao(id);
        missaoVooRepository.delete(missaoVoo);
    }

    private MissaoVoo buscarMissao(Long id) {
        return missaoVooRepository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Missão de voo não encontrada."));
    }

    private MissaoVooResponseDTO toResponse(MissaoVoo missao) {
        return new MissaoVooResponseDTO(
                missao.getIdMissao(),
                missao.getTitulo(),
                missao.getLocalOperacao(),
                missao.getDataPrevista(),
                missao.getAreaMapeadaKm2(),
                missao.getStatus(),
                missao.getPiloto().getIdPiloto(),
                missao.getPiloto().getNome(),
                missao.getDrone().getIdDrone(),
                missao.getDrone().getIdentificador()
        );

    }
}
