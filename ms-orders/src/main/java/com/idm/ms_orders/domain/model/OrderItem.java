package com.idm.ms_orders.domain.model;

import java.math.BigDecimal;

public record OrderItem(Long productId, Integer quantity, BigDecimal subtotal) {
}