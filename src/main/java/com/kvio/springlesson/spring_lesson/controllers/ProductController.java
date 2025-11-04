package com.kvio.springlesson.spring_lesson.controllers;


import com.kvio.springlesson.spring_lesson.models.Product;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private Map<Long, Product> productStore = new HashMap<>();
    private AtomicLong counter = new AtomicLong(1);

    public ProductController() {
        productStore.put(1L, new Product(1L, "Laptop", 55000, "Electronics"));
        productStore.put(2L, new Product(2L, "Table", 8000, "Furniture"));
    }


    @GetMapping
    public List<Product> getAllProducts() {
        return new ArrayList<>(productStore.values());
    }

    // Get product by ID
    @GetMapping("/{id}")
    public ResponseEntity<Product> getProduct(@PathVariable Long id) {
        Product product = productStore.get(id);
        if (product == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(product);
    }

    @PostMapping
    public ResponseEntity<Product> createProduct(@RequestBody Product input) {
        long id = counter.getAndIncrement();
        input.setId(id);
        productStore.put(id, input);
        return ResponseEntity.status(HttpStatus.CREATED).body(input);
    }

    // Update product
    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(@PathVariable Long id, @RequestBody Product input) {
        if (!productStore.containsKey(id)) return ResponseEntity.notFound().build();
        input.setId(id);
        productStore.put(id, input);
        return ResponseEntity.ok(input);
    }

    // Delete product
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        if (!productStore.containsKey(id)) return ResponseEntity.notFound().build();
        productStore.remove(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/count")
    public int countProducts() {
        return productStore.size();
    }
}
