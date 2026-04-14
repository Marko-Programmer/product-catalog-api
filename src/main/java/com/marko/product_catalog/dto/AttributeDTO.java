package com.marko.product_catalog.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AttributeDTO(

        @NotBlank(message = "Attribute key cannot be empty")
        @Size(max = 255)
        String key,

        @NotBlank(message = "Attribute value cannot be empty")
        @Size(max = 255)
        String value
) {}