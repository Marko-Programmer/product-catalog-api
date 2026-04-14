package com.marko.product_catalog.service;

import com.marko.product_catalog.dto.AttributeDTO;
import com.marko.product_catalog.dto.ProductRequestDTO;
import com.marko.product_catalog.dto.ProductResponseDTO;
import com.marko.product_catalog.exception.ResourceNotFoundException;
import com.marko.product_catalog.mapper.ProductMapper;
import com.marko.product_catalog.model.Producer;
import com.marko.product_catalog.model.Product;
import com.marko.product_catalog.model.ProductAttribute;
import com.marko.product_catalog.repository.ProducerRepository;
import com.marko.product_catalog.repository.ProductRepository;
import com.marko.product_catalog.specification.ProductSpecification;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final ProducerRepository producerRepository;

    @Transactional(readOnly = true)
    public List<ProductResponseDTO> getAllProducts() {
        return productRepository.findAll().stream()
                .map(ProductMapper::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<ProductResponseDTO> searchProducts(
            String name,
            Long producerId,
            java.math.BigDecimal minPrice,
            java.math.BigDecimal maxPrice
    ) {
        return productRepository.findAll(
                        ProductSpecification.hasName(name)
                                .and(ProductSpecification.hasProducerId(producerId))
                                .and(ProductSpecification.priceGreaterThan(minPrice))
                                .and(ProductSpecification.priceLessThan(maxPrice))
                )
                .stream()
                .map(ProductMapper::toDto)
                .toList();
    }

    @Transactional
    public ProductResponseDTO createProduct(ProductRequestDTO requestDTO) {

        Producer producer = producerRepository.findById(requestDTO.producerId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Producer with ID " + requestDTO.producerId() + " not found"));

        Product product = Product.builder()
                .name(requestDTO.name())
                .description(requestDTO.description())
                .price(requestDTO.price())
                .producer(producer)
                .build();

        List<AttributeDTO> attrs =
                requestDTO.attributes() != null ? requestDTO.attributes() : List.of();

        List<ProductAttribute> attributes = attrs.stream()
                .map(dto -> ProductAttribute.builder()
                        .attributeKey(dto.key())
                        .attributeValue(dto.value())
                        .product(product)
                        .build())
                .toList();

        product.setAttributes(attributes);

        Product saved = productRepository.save(product);

        return ProductMapper.toDto(saved);
    }

    @Transactional
    public ProductResponseDTO updateProduct(Long id, ProductRequestDTO requestDTO) {

        Product product = productRepository.findById(id)
                .orElseThrow(() ->
                        new ResourceNotFoundException("Product with ID " + id + " not found"));

        Producer producer = producerRepository.findById(requestDTO.producerId())
                .orElseThrow(() ->
                        new ResourceNotFoundException("Producer with ID " + requestDTO.producerId() + " not found"));

        product.setName(requestDTO.name());
        product.setDescription(requestDTO.description());
        product.setPrice(requestDTO.price());
        product.setProducer(producer);

        product.getAttributes().clear();

        List<AttributeDTO> attrs =
                requestDTO.attributes() != null ? requestDTO.attributes() : List.of();

        List<ProductAttribute> newAttributes = attrs.stream()
                .map(dto -> ProductAttribute.builder()
                        .attributeKey(dto.key())
                        .attributeValue(dto.value())
                        .product(product)
                        .build())
                .toList();

        product.getAttributes().addAll(newAttributes);

        return ProductMapper.toDto(product);
    }


    @Transactional
    public void deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            throw new ResourceNotFoundException("Product with ID " + id + " not found");
        }
        productRepository.deleteById(id);
    }
}