package com.idm.ms_orders.domain.model;

import java.math.BigDecimal;

public record ProductInfo(Long id, String name, BigDecimal price, Integer stock) {
}