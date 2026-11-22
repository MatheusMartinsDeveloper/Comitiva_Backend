package com.matheus.comitiva.products.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum ProductCategory {
    MARMITA("marmita"),
    COMPLEMENTO("complemento"),
    BEBIDA("bebida"),
    SOBREMESA("sobremesa");

    private final String value;

    ProductCategory(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }

    @JsonCreator
    public static ProductCategory fromValue(String value) {
        if (value == null) return null;
        for (ProductCategory category : ProductCategory.values()) {
            if (category.value.equalsIgnoreCase(value)) {
                return category;
            }
        }
        throw new IllegalArgumentException("Categoria inválida: " + value);
    }
}