package com.infnet.catalog.controller;

import com.infnet.catalog.model.Product;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Collection;
import java.util.Map;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final Map<Long, Product> db = Map.of(
            1L, new Product(1L, "Cabo UTP Cat6", new BigDecimal("199.90")),
            2L, new Product(2L, "Conector RJ45", new BigDecimal("4.50")),
            3L, new Product(3L, "Patch Panel 24p", new BigDecimal("349.00"))
    );

    @GetMapping
    public Collection<Product> list() {
        return db.values();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> byId(@PathVariable Long id) {
        Product product = db.get(id);
        return product == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(product);
    }
}