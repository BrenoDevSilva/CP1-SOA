package com.example.clinica.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record MedicoCreateDTO(
        @NotBlank(message = "Nome não pode estar em branco")
        String nome,

        @NotBlank(message = "CRM não pode estar em branco")
        @Pattern(regexp = "\\d{4,6}", message = "CRM deve conter entre 4 e 6 dígitos")
        String crm
) {}