package org.example.dronelog.controller;

import jakarta.validation.Valid;
import org.example.dronelog.dto.PilotoRequestDTO;
import org.example.dronelog.dto.PilotoResponseDTO;
import org.example.dronelog.model.StatusMissao;
import org.example.dronelog.service.PilotoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/pilotos")
public class PilotoController {

    private final PilotoService pilotoService;

    public PilotoController(PilotoService pilotoService) {
        this.pilotoService = pilotoService;
    }


    @PostMapping
    public PilotoResponseDTO cadastrar(@RequestBody @Valid PilotoRequestDTO dto) {
        return pilotoService.cadastrar(dto);
    }
    @GetMapping("/listar")
    public List<PilotoResponseDTO> listar(@RequestParam(required = false) StatusMissao status, @RequestParam(required = false) LocalDate dataPrevista,String localOperacao ) {
        return pilotoService.listar(status,dataPrevista,localOperacao);
    }

    @PutMapping("/{id}")
    public PilotoResponseDTO atualizar(@PathVariable Long id, @RequestBody PilotoRequestDTO dto) {

        // TODO: finalizar o fluxo de atualização.
        return pilotoService.atualizar(id, dto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        // TODO: encaminhar a remoção para a camada adequada.
        return ResponseEntity.noContent().build();
    }
}
