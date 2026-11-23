package com.matheus.comitiva.user.entity;

import java.time.LocalDateTime;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import com.matheus.comitiva.user.enums.UserRole;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity 
@Table (name = "tb_users")
@EntityListeners (AuditingEntityListener.class)
@Data 
@NoArgsConstructor 
public class User {

    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, name = "full_name")
    @NotNull  
    private String fullName;
    
    @Column(nullable = false, unique = true) 
    @NotNull 
    private String telephone;

    @Column(nullable = false)
    @NotNull 
    private String password;

    @Column(nullable = true)
    private String email;

    private Integer points = 0;

    @Column (name = "welcome_points")
    private Integer welcomePoints = 1;

    @Column(name = "role", nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    private UserRole role = UserRole.CLIENTE;

    private Boolean alert;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}