package com.idm.ms_orders.domain.model;

import java.math.BigDecimal;
import java.util.List;

public record Order(Long id, List<OrderItem> items, BigDecimal total) {
}