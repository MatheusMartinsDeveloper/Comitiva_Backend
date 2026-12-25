package com.matheus.comitiva.user.dto;

import jakarta.validation.constraints.NotBlank;

public record LoginDto(
        @NotBlank(message = "Telefone é obrigatório")
        String telephone,

        @NotBlank(message = "Senha é obrigatória")
        String password
) {}