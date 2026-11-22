package com.matheus.comitiva.products.dishes.controller;

import com.matheus.comitiva.products.dishes.dto.CreateDishDto;
import com.matheus.comitiva.products.dishes.entity.Dish;
import com.matheus.comitiva.products.dishes.service.DishService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class DishController {

    private final DishService dishService;

    public DishController(DishService dishService) {
        this.dishService = dishService;
    }

    @PostMapping
    public ResponseEntity<Dish> create(@RequestBody @Valid CreateDishDto dto) {
        Dish savedDish = dishService.createDish(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedDish);
    }

    @GetMapping
    public ResponseEntity<List<Dish>> findAll() {
        List<Dish> dishes = dishService.findAll();
        return ResponseEntity.ok(dishes);
    }
}