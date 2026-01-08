package com.idm.ms_orders.domain.ports.out;

import com.idm.ms_orders.domain.model.Order;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface OrderRepositoryPort {
    Mono<Order> save(Order order);

    Flux<Order> findAll();
}