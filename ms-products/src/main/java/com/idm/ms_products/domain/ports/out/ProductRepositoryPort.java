package com.idm.ms_products.domain.ports.out;

import com.idm.ms_products.domain.model.Product;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ProductRepositoryPort {
    Flux<Product> findAll();

    Mono<Product> findById(Long id);
}
