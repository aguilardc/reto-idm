package com.idm.ms_products.application.service;

import com.idm.ms_products.domain.model.Product;
import com.idm.ms_products.domain.ports.out.ProductRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepositoryPort productRepositoryPort;

    public Flux<Product> getAllProducts() {
        return productRepositoryPort.findAll();
    }

    public Mono<Product> getProductById(Long id) {
        return productRepositoryPort.findById(id)
                .switchIfEmpty(Mono.error(new RuntimeException("Product not found")));
    }
}
