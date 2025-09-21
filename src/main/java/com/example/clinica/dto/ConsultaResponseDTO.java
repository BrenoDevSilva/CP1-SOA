package com.example.clinica.dto;

import com.example.clinica.domain.model.StatusConsulta;
import java.time.LocalDateTime;

public record ConsultaResponseDTO(
        Long id,
        Long pacienteId,
        String nomePaciente,
        Long medicoId,
        String nomeMedico,
        LocalDateTime dataHora,
        StatusConsulta status
) {}