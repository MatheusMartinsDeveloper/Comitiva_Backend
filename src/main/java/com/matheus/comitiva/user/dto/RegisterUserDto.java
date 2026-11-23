package com.matheus.comitiva.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterUserDto(
        @NotBlank (message = "Nome completo é obrigatório")
        String fullName,

        @NotBlank(message = "Telefone é obrigatório")
        String telephone,

        @NotBlank(message = "Senha é obrigatória")
        @Size (min = 6, message = "A senha deve ter no mínimo 6 caracteres")
        String password,

        @Email (message = "E-mail inválido")
        String email,

        Boolean alert
) {}