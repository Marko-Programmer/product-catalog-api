package com.marko.product_catalog.mapper;


import com.marko.product_catalog.dto.*;
import com.marko.product_catalog.model.*;

import java.util.List;

public class ProductMapper {

    public static ProductResponseDTO toDto(Product product) {
        if (product == null) return null;

        return new ProductResponseDTO(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice(),
                mapProducer(product.getProducer()),
                mapAttributes(product.getAttributes())
        );
    }

    public static Product toEntity(ProductRequestDTO dto, Producer producer) {

        if (dto == null) return null;

        Product product = new Product();

        product.setName(dto.name());
        product.setDescription(dto.description());
        product.setPrice(dto.price());
        product.setProducer(producer);

        List<ProductAttribute> attributes =
                mapAttributesToEntity(dto.attributes(), product);

        product.setAttributes(attributes);

        return product;
    }

    private static ProducerDTO mapProducer(Producer producer) {
        if (producer == null) return null;

        return new ProducerDTO(
                producer.getId(),
                producer.getName()
        );
    }

    private static List<AttributeDTO> mapAttributes(List<ProductAttribute> attributes) {
        if (attributes == null) return List.of();

        return attributes.stream()
                .map(a -> new AttributeDTO(
                        a.getAttributeKey(),
                        a.getAttributeValue()
                ))
                .toList();
    }

    private static List<ProductAttribute> mapAttributesToEntity(
            List<AttributeDTO> dtos,
            Product product
    ) {
        if (dtos == null || dtos.isEmpty()) {
            return List.of();
        }

        return dtos.stream()
                .map(dto -> {
                    ProductAttribute attr = new ProductAttribute();
                    attr.setAttributeKey(dto.key());
                    attr.setAttributeValue(dto.value());
                    attr.setProduct(product);
                    return attr;
                })
                .toList();
    }
}