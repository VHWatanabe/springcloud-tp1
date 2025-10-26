package com.infnet.catalog.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public record Product(
        @NotNull Long id,
        @NotBlank String name,
        @NotNull BigDecimal price
) {}