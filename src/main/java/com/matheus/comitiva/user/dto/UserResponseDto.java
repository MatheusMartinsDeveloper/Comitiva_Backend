package com.matheus.comitiva.user.dto;

import java.time.LocalDateTime;
import com.matheus.comitiva.user.entity.User;
import com.matheus.comitiva.user.enums.UserRole;

public record UserResponseDto(
        Long id,
        String fullName,
        String telephone,
        String email,
        UserRole role,
        Integer points,
        Integer welcomePoints,
        Boolean alert,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
    public static UserResponseDto fromEntity(User user) {
        return new UserResponseDto(
                user.getId(),
                user.getFullName(),
                user.getTelephone(),
                user.getEmail(),
                user.getRole(),
                user.getPoints(),
                user.getWelcomePoints(),
                user.getAlert(),
                user.getCreatedAt(),
                user.getUpdatedAt()
        );
    }
}