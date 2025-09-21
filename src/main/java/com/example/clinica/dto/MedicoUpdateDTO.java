package com.example.clinica.dto;

import jakarta.validation.constraints.NotBlank;

public record MedicoUpdateDTO(
        @NotBlank(message = "Nome não pode estar em branco")
        String nome
) {}