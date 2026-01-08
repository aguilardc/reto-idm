package com.idm.ms_products.infrastructure.adapters.output.persistence;

import com.idm.ms_products.domain.model.Product;
import com.idm.ms_products.domain.ports.out.ProductRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class ProductPersistenceAdapter implements ProductRepositoryPort {
    private final ProductR2dbcRepository r2dbcRepository;

    @Override
    public Flux<Product> findAll() {
        return r2dbcRepository.findAll()
                .map(this::toDomain);
    }

    @Override
    public Mono<Product> findById(Long id) {
        return r2dbcRepository.findById(id)
                .map(this::toDomain);
    }

    private Product toDomain(ProductEntity entity) {
        return new Product(
                entity.getId(),
                entity.getName(),
                entity.getPrice(),
                entity.getStock()
        );
    }
}
