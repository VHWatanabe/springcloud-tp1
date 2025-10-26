package com.infnet.order.web;

import com.infnet.order.client.CatalogClient;
import feign.FeignException;
import jakarta.validation.constraints.Min;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;

@Validated
@RestController
@RequestMapping("/orders")
public class QuoteController {

    private final CatalogClient catalog;

    public QuoteController(CatalogClient catalog) {
        this.catalog = catalog;
    }

    @GetMapping("/quote")
    public ResponseEntity<QuoteResponse> quote(@RequestParam Long productId,
                                               @RequestParam(defaultValue = "1") @Min(1) int qty) {
        try {
            var p = catalog.getById(productId);
            var total = p.price().multiply(BigDecimal.valueOf(qty));
            return ResponseEntity.ok(new QuoteResponse(p.id(), p.name(), qty, p.price(), total));
        } catch (FeignException.NotFound e) {
            return ResponseEntity.notFound().build();
        }
    }

    public record QuoteResponse(Long productId, String name, int qty, BigDecimal unitPrice, BigDecimal total) {}
}