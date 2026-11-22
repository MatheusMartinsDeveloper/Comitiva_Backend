package com.matheus.comitiva.products.dishes.dto;

import java.math.BigDecimal;

import com.matheus.comitiva.products.dishes.entity.DishSize;

public record DishSizeResponseDto(
    String id,
    String size,
    BigDecimal price,
    String weight
) {
    public static DishSizeResponseDto fromEntity(DishSize dishSize) {
        return new DishSizeResponseDto(
            dishSize.getId(),
            dishSize.getSize(),
            dishSize.getPrice(),
            dishSize.getWeight()
        );
    }
}