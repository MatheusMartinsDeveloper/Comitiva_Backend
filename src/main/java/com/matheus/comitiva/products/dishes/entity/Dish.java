package com.matheus.comitiva.products.dishes.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.matheus.comitiva.products.enums.ProductCategory;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tb_products")
@EntityListeners(AuditingEntityListener.class)
@Data
@NoArgsConstructor
public class Dish {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "O nome é obrigatório")
    @Size(max = 100, message = "O nome deve ter no máximo 100 caracteres")
    @Column(nullable = false, length = 100)
    private String name;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "image_url")
    private String imageUrl;

    @NotNull(message = "A categoria é obrigatória")
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private ProductCategory category;

    @Column(name = "is_daily_special", nullable = true)
    private boolean isDailySpecial = false;

    @Column(name = "is_paused", nullable = true)
    private boolean isPaused = false;

    @Column(name = "fire_time", nullable = true)
    private String fireTime;

    @Min(value = 0, message = "A quantidade de porções não pode ser negativa")
    @Column(name = "servings_left", nullable = true)
    private Integer servingsLeft = 0;

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference 
    private List<DishSize> sizes = new ArrayList<>();

    public void addSize(DishSize size) {
        sizes.add(size);
        size.setProduct(this);
    }

    public void removeSize(DishSize size) {
        sizes.remove(size);
        size.setProduct(null);
    }

    @OneToMany(mappedBy = "product", cascade = CascadeType.ALL, orphanRemoval = true)
    @JsonManagedReference
    private List<Side> sides = new ArrayList<>();

    public void addSide(Side side) {
        sides.add(side);
        side.setProduct(this);
    }

    public void removeSide(Side side) {
        sides.remove(side);
        side.setProduct(null);
    }

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @LastModifiedDate
    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}