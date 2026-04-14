package com.marko.product_catalog.specification;

import com.marko.product_catalog.model.Product;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;

public class ProductSpecification {

    public static Specification<Product> hasName(String name) {
        return (root, query, cb) ->
                name == null ? null :
                        cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%");
    }

    public static Specification<Product> hasProducerId(Long producerId) {
        return (root, query, cb) ->
                producerId == null ? null :
                        cb.equal(root.get("producer").get("id"), producerId);
    }

    public static Specification<Product> priceGreaterThan(BigDecimal min) {
        return (root, query, cb) ->
                min == null ? null :
                        cb.greaterThanOrEqualTo(root.get("price"), min);
    }

    public static Specification<Product> priceLessThan(BigDecimal max) {
        return (root, query, cb) ->
                max == null ? null :
                        cb.lessThanOrEqualTo(root.get("price"), max);
    }
}