package starter.dto.product;

import starter.model.Product;

public record ProductResponse(Long id, String name, int price) {
    public static ProductResponse from(Product product) {
        return new ProductResponse(product.id(), product.name(), product.price());
    }
}
