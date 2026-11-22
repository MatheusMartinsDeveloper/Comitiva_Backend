package com.matheus.comitiva.products.dishes.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.util.List;

public record CreateDishDto(
    @NotBlank(message = "O nome é obrigatório")
    @Size(max = 100, message = "O nome deve ter no máximo 100 caracteres")
    String name,

    String description,

    String imageUrl,

    @NotBlank(message = "A categoria é obrigatória")
    String category,

    Boolean isDailySpecial,

    Boolean isPaused,

    String fireTime,

    @Min(value = 0, message = "A quantidade de porções não pode ser negativa")
    Integer servingsLeft,

    
    @Valid List<DishSizeRequestDto> sizes,

    List<SideRequestDto> sides
) {}