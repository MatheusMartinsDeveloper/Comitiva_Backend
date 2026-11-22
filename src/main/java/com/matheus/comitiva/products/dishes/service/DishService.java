package com.matheus.comitiva.products.dishes.service;

import com.matheus.comitiva.products.dishes.dto.*;
import com.matheus.comitiva.products.dishes.entity.Dish;
import com.matheus.comitiva.products.dishes.entity.DishSize;
import com.matheus.comitiva.products.dishes.entity.Side;
import com.matheus.comitiva.products.dishes.repository.DishRepository;
import com.matheus.comitiva.products.enums.ProductCategory;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class DishService {

    private final DishRepository dishRepository;

    public DishService(DishRepository dishRepository) {
        this.dishRepository = dishRepository;
    }

    @Transactional
    public Dish createDish(CreateDishDto dto) {
        Dish dish = new Dish();
        dish.setName(dto.name());
        dish.setDescription(dto.description());
        dish.setImageUrl(dto.imageUrl());
        dish.setCategory(ProductCategory.fromValue(dto.category()));
        dish.setDailySpecial(dto.isDailySpecial() != null ? dto.isDailySpecial() : false);
        dish.setPaused(dto.isPaused() != null ? dto.isPaused() : false);
        dish.setFireTime(dto.fireTime());
        dish.setServingsLeft(dto.servingsLeft() != null ? dto.servingsLeft() : 0);

        if (dto.sizes() != null) {
            dto.sizes().forEach(sDto -> {
                DishSize size = new DishSize();
                size.setSize(sDto.size());
                size.setPrice(sDto.price());
                size.setWeight(sDto.weight());
                dish.addSize(size);
            });
        }

        if (dto.sides() != null) {
            dto.sides().forEach(sDto -> {
                Side side = new Side();
                side.setName(sDto.name());
                side.setType(sDto.type());
                side.setPrice(sDto.price());
                side.setPaused(sDto.isPaused());
                dish.addSide(side);
            });
        }

        return dishRepository.save(dish);
    }

    @Transactional(readOnly = true)
    public List<Dish> findAll() {
        return dishRepository.findAll();
    }
}