
package com.example.product.repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.example.product.Product;

public class ProductRepository {

    private final List<Product> products = new ArrayList<>();

    // Constructor: Initialize sample products
    public ProductRepository() {

        products.add(Product.newBuilder()
                .setProductId(1)
                .setName("Laptop")
                .setDescription("Gaming laptop")
                .setPrice(1500.0)
                .setAvailable(true)
                .setCategory("Electronics")
                .build());

        products.add(Product.newBuilder()
                .setProductId(2)
                .setName("Smartphone")
                .setDescription("Android smartphone")
                .setPrice(800.0)
                .setAvailable(true)
                .setCategory("Electronics")
                .build());

        products.add(Product.newBuilder()
                .setProductId(3)
                .setName("Java Programming")
                .setDescription("Programming book")
                .setPrice(40.0)
                .setAvailable(true)
                .setCategory("Books")
                .build());

        products.add(Product.newBuilder()
                .setProductId(4)
                .setName("Clean Code")
                .setDescription("Software development book")
                .setPrice(35.0)
                .setAvailable(false)
                .setCategory("Books")
                .build());

        products.add(Product.newBuilder()
                .setProductId(5)
                .setName("Desk Lamp")
                .setDescription("LED desk lamp")
                .setPrice(25.0)
                .setAvailable(true)
                .setCategory("Home")
                .build());

        products.add(Product.newBuilder()
                .setProductId(6)
                .setName("Backpack")
                .setDescription("Travel backpack")
                .setPrice(60.0)
                .setAvailable(false)
                .setCategory("Accessories")
                .build());

        products.add(Product.newBuilder()
                .setProductId(7)
                .setName("Headphones")
                .setDescription("Wireless headphones")
                .setPrice(120.0)
                .setAvailable(true)
                .setCategory("Electronics")
                .build());
    }

    // Find a product by ID
    public Optional<Product> findById(int productId) {

        return products.stream()
                .filter(product -> product.getProductId() == productId)
                .findFirst();
    }

    // Return all products
    public List<Product> findAll() {

        return new ArrayList<>(products);
    }

    // Return only available products
    public List<Product> findAvailable() {

        return products.stream()
                .filter(Product::getAvailable)
                .toList();
    }
}
