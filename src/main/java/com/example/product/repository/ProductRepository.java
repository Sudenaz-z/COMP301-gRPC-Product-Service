package com.example.product.repository;

import java.util.List;
import java.util.Optional;
import com.example.product.Product;

/**
 * TODO: Implement an in-memory repository containing at least seven products.
 * Include several categories and both available and unavailable products.
 *
 * After completing product.proto, import the generated Product message and
 * implement the methods below.
 */
public class ProductRepository {

    // TODO: Store products in an appropriate collection.

    private final List<Product> products = List.of(
            Product.newBuilder()
                    .setProductId(1)
                    .setName("Laptop")
                    .setDescription("Gaming laptop")
                    .setPrice(1200.0)
                    .setAvailable(true)
                    .setCategory("Electronics")
                    .setRating(4.8f)
                    .build(),

            Product.newBuilder()
                    .setProductId(2)
                    .setName("Headphones")
                    .setDescription("Wireless headphones")
                    .setPrice(150.0)
                    .setAvailable(true)
                    .setCategory("Electronics")
                    .build(),

            Product.newBuilder()
                    .setProductId(3)
                    .setName("Java Programming")
                    .setDescription("Java programming book")
                    .setPrice(45.0)
                    .setAvailable(true)
                    .setCategory("Books")
                    .build(),

            Product.newBuilder()
                    .setProductId(4)
                    .setName("Design Patterns")
                    .setDescription("Software design book")
                    .setPrice(50.0)
                    .setAvailable(false)
                    .setCategory("Books")
                    .build(),

            Product.newBuilder()
                    .setProductId(5)
                    .setName("Table Lamp")
                    .setDescription("LED table lamp")
                    .setPrice(35.0)
                    .setAvailable(true)
                    .setCategory("Home")
                    .build(),

            Product.newBuilder()
                    .setProductId(6)
                    .setName("Coffee Machine")
                    .setDescription("Automatic coffee machine")
                    .setPrice(250.0)
                    .setAvailable(false)
                    .setCategory("Home")
                    .build(),

            Product.newBuilder()
                    .setProductId(7)
                    .setName("Backpack")
                    .setDescription("Daily backpack")
                    .setPrice(60.0)
                    .setAvailable(true)
                    .setCategory("Accessories")
                    .build()
    );

    public Optional<com.example.product.Product> findById(int productId) {
        // TODO: Find and return a product by its ID.
        return products.stream()
                .filter(p -> p.getProductId() == productId)
                .findFirst();
    }

    public List<com.example.product.Product> findAll() {
        // TODO: Return all products.
        return products;
    }

    public List<com.example.product.Product> findAvailable() {
        // TODO: Return only products whose available field is true.
        return products.stream()
                .filter(Product::getAvailable)
                .toList();
    }
}