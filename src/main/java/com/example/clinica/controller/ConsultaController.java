package com.example.clinica.controller;

import com.example.clinica.dto.ConsultaCreateDTO;
import com.example.clinica.dto.ConsultaResponseDTO;
import com.example.clinica.service.ConsultaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

@RestController
@RequestMapping("/consultas")
@RequiredArgsConstructor
@Tag(name = "Consultas", description = "Operações de agendamento e cancelamento de consultas")
public class ConsultaController {

    private final ConsultaService consultaService;

    @PostMapping
    @Operation(summary = "Agenda uma nova consulta")
    public ResponseEntity<ConsultaResponseDTO> agendar(@Valid @RequestBody ConsultaCreateDTO dto, UriComponentsBuilder uriBuilder) {
        ConsultaResponseDTO responseDTO = consultaService.agendar(dto);
        var uri = uriBuilder.path("/consultas/{id}").buildAndExpand(responseDTO.id()).toUri();
        return ResponseEntity.created(uri).body(responseDTO);
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Cancela uma consulta agendada")
    public ResponseEntity<Void> cancelar(@PathVariable Long id) {
        consultaService.cancelar(id);
        return ResponseEntity.noContent().build();
    }
}