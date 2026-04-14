package com.marko.product_catalog.dto;

import java.math.BigDecimal;
import java.util.List;

public record ProductResponseDTO(
         Long id,
         String name,
         String description,
         BigDecimal price,
         ProducerDTO producer,
         List<AttributeDTO> attributes
) {
}
