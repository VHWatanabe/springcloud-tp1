package com.infnet.order.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.math.BigDecimal;

@FeignClient(name = "catalog", url = "${catalog.base-url}")
public interface CatalogClient {
    @GetMapping("/products/{id}")
    ProductDto getById(@PathVariable("id") Long id);

    record ProductDto(Long id, String name, BigDecimal price) {}
}
