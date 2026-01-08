package com.idm.ms_orders.application.service;

import com.idm.ms_orders.domain.model.Order;
import com.idm.ms_orders.domain.model.OrderItem;
import com.idm.ms_orders.domain.ports.out.OrderRepositoryPort;
import com.idm.ms_orders.domain.ports.out.ProductExternalPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepositoryPort orderRepository;
    private final ProductExternalPort productExternalPort;

    public Mono<Order> createOrder(Long productId, Integer quantity) {
        return productExternalPort.getProductById(productId)
                .switchIfEmpty(Mono.error(new RuntimeException("Producto no encontrado")))
                .filter(product -> product.stock() >= quantity)
                .switchIfEmpty(Mono.error(new RuntimeException("Stock insuficiente")))
                .flatMap(product -> {
                    BigDecimal subtotal = product.price().multiply(BigDecimal.valueOf(quantity));
                    OrderItem item = new OrderItem(productId, quantity, subtotal);

                    Order newOrder = new Order(null, List.of(item), subtotal);
                    return orderRepository.save(newOrder);
                });
    }

    public Flux<Order> getAllOrders() {
        return orderRepository.findAll();
    }
}