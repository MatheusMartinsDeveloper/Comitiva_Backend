package com.matheus.comitiva.products.dishes.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Entity
@Table(name = "tb_sides")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Side {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @NotBlank(message = "O nome do acompanhamento é obrigatório")
    @Column(nullable = false, length = 100)
    private String name;

    @NotBlank(message = "O tipo do acompanhamento é obrigatório")
    @Column(nullable = false, length = 20)
    private String type;

    @NotNull
    @Min(value = 0, message = "O preço não pode ser negativo")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price = BigDecimal.ZERO;

    @Column(name = "is_paused", nullable = false)
    private boolean isPaused = false;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id", nullable = true)
    @JsonBackReference
    private Dish product;
}