package com.marko.product_catalog.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.util.List;

public record ProductRequestDTO(

        @NotBlank(message = "Product name cannot be empty")
        @Size(max = 255)
        String name,

        @Size(max = 2000)
        String description,

        @NotNull(message = "Price is required")
        @Positive(message = "Price must be greater than 0")
        BigDecimal price,

        @NotNull(message = "ProducerId is required")
        Long producerId,

        List<AttributeDTO> attributes
) {
    public List<AttributeDTO> attributes() {
        return attributes == null ? List.of() : attributes;
    }}

