package com.matheus.comitiva.products.dishes.dto;

import java.math.BigDecimal;

import com.matheus.comitiva.products.dishes.entity.Side;

public record SideResponseDto(
    String id,
    String name,
    String type,
    BigDecimal price,
    boolean isPaused
) {
    public static SideResponseDto fromEntity(Side side) {
        return new SideResponseDto(
            side.getId(),
            side.getName(),
            side.getType(),
            side.getPrice(),
            side.isPaused()
        );
    }
}