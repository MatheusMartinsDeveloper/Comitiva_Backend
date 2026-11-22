package com.matheus.comitiva.products.dishes.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;

public record SideRequestDto(
    @NotBlank(message = "O nome do acompanhamento é obrigatório")
    @Size(max = 100, message = "O nome deve ter no máximo 100 caracteres")
    String name,

    @NotBlank(message = "O tipo do acompanhamento é obrigatório")
    @Size(max = 20, message = "O tipo deve ter no máximo 20 caracteres")
    String type,

    @NotNull(message = "O preço é obrigatório")
    @Min(value = 0, message = "O preço não pode ser negativo")
    BigDecimal price,

    Boolean isPaused
) {
    public SideRequestDto {
        if (isPaused == null) {
            isPaused = false;
        }
    }
}