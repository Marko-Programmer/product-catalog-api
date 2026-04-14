package com.marko.product_catalog.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record ProducerDTO(

        @NotNull
        Long id,

        @NotBlank
        @Size(max = 255)
        String name
) {}