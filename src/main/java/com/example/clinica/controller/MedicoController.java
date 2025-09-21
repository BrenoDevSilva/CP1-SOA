package com.example.clinica.controller;

import com.example.clinica.dto.MedicoCreateDTO;
import com.example.clinica.dto.MedicoResponseDTO;
import com.example.clinica.dto.MedicoUpdateDTO;
import com.example.clinica.service.MedicoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/medicos")
@RequiredArgsConstructor
@Tag(name = "Médicos", description = "Operações relacionadas a médicos")
public class MedicoController {

    private final MedicoService medicoService;

    @PostMapping
    @Operation(summary = "Cria um novo médico")
    public ResponseEntity<MedicoResponseDTO> criar(@Valid @RequestBody MedicoCreateDTO dto, UriComponentsBuilder uriBuilder) {
        MedicoResponseDTO responseDTO = medicoService.criar(dto);
        var uri = uriBuilder.path("/medicos/{id}").buildAndExpand(responseDTO.id()).toUri();
        return ResponseEntity.created(uri).body(responseDTO);
    }

    @GetMapping
    @Operation(summary = "Lista todos os médicos de forma paginada")
    public ResponseEntity<Page<MedicoResponseDTO>> listar(@ParameterObject Pageable pageable) {
        return ResponseEntity.ok(medicoService.listar(pageable));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Busca um médico pelo ID")
    public ResponseEntity<MedicoResponseDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(medicoService.buscarPorId(id));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualiza os dados de um médico")
    public ResponseEntity<MedicoResponseDTO> atualizar(@PathVariable Long id, @Valid @RequestBody MedicoUpdateDTO dto) {
        return ResponseEntity.ok(medicoService.atualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Exclui um médico")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        medicoService.deletar(id);
        return ResponseEntity.noContent().build();
    }
}