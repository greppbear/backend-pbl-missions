package starter.model;

public record Product(Long id, String name, int stock) {
    public Product decrease(int quantity) {
        return new Product(id, name, stock - quantity);
    }
}
