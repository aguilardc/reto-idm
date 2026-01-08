package com.idm.ms_products.infrastructure.adapters.output.persistence;

import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductR2dbcRepository extends ReactiveCrudRepository<ProductEntity, Long> {
}
