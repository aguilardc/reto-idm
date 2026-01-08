package com.idm.ms_products.domain.model;

import java.math.BigDecimal;

public record Product(
        Long id,
        String name,
        BigDecimal price,
        Integer stock
) {
}
