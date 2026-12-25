package com.matheus.comitiva.user.dto;

public record LoginResponseDto(
        String token,
        String tokenType,
        UserResponseDto user
) {}