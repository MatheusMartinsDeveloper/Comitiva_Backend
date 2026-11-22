package com.matheus.comitiva.products.dishes.repository;

import com.matheus.comitiva.products.dishes.entity.Dish;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DishRepository extends JpaRepository<Dish, Long> {}