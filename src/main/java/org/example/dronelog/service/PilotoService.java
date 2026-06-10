package org.example.dronelog.service;

import org.example.dronelog.dto.PilotoRequestDTO;
import org.example.dronelog.dto.PilotoResponseDTO;
import org.example.dronelog.exception.RecursoNaoEncontradoException;
import org.example.dronelog.model.Piloto;
import org.example.dronelog.model.StatusMissao;
import org.example.dronelog.repository.PilotoRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class PilotoService {

    private final PilotoRepository pilotoRepository;
    public PilotoService(PilotoRepository pilotoRepository) {
        this.pilotoRepository = pilotoRepository;
    }


    public List<PilotoResponseDTO> listar(StatusMissao status, LocalDate localOperacao, String dataPrevista) {

        return pilotoRepository.findAll().stream().map(this::toResponse).toList();
    }

    public PilotoResponseDTO buscarPorId(Long id) {
        Piloto piloto = buscarPiloto(id);
        return toResponse(piloto);
    }

    public PilotoResponseDTO cadastrar(PilotoRequestDTO dto) {
        Piloto piloto = new Piloto();
        piloto.setNome(dto.nome());
        piloto.setRegistroAnac(dto.registroAnac());
        piloto.setEmail(dto.email());
        piloto.setAtivo(dto.ativo());



        return toResponse(pilotoRepository.save(piloto));
    }

    public PilotoResponseDTO atualizar(Long id, PilotoRequestDTO dto) {
        Piloto piloto = buscarPiloto(id);
        piloto.setNome(dto.nome());
        piloto.setRegistroAnac(dto.registroAnac());
        piloto.setEmail(dto.email());
        piloto.setAtivo(dto.ativo());


        return toResponse(pilotoRepository.save(piloto));
    }

    public void deletar(Long id) {
        Piloto piloto = buscarPiloto(id);
        if (piloto != null) {
            pilotoRepository.delete(piloto);
        }

        pilotoRepository.delete(piloto);
    }

    public Piloto buscarPiloto(Long id) {
        Piloto piloto = buscarPiloto(id);
        return pilotoRepository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException("Piloto não encontrado."));
    }

    private PilotoResponseDTO toResponse(Piloto piloto) {

        return new PilotoResponseDTO(
                piloto.getIdPiloto(),
                piloto.getNome(),
                piloto.getRegistroAnac(),
                piloto.getEmail(),
                piloto.getAtivo()

        );
    }
}
