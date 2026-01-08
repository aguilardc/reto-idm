package com.idm.ms_orders.infrastructure.adapters.output.persistence;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderR2dbcRepository extends ReactiveCrudRepository<OrderEntity, Long> {}