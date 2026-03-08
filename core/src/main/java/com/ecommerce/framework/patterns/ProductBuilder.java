package com.ecommerce.framework.patterns;

import com.ecommerce.framework.models.Product;

import java.math.BigDecimal;

/**
 * Fluent builder for {@link Product} instances used in tests.
 */

public class ProductBuilder {

    private final Product product = new Product();

    private ProductBuilder() {
    }

    public static ProductBuilder aProduct() {
        return new ProductBuilder();
    }

    public ProductBuilder withTitle(String title) {
        product.setTitle(title);
        return this;
    }

    public ProductBuilder withDescription(String description) {
        product.setDescription(description);
        return this;
    }

    public ProductBuilder withPrice(BigDecimal price) {
        product.setPrice(price);
        return this;
    }

    public ProductBuilder withCategory(String category) {
        product.setCategory(category);
        return this;
    }

    public Product build() {
        return product;
    }



}
