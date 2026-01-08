package com.idm.ms_orders.domain.ports.out;

import com.idm.ms_orders.domain.model.ProductInfo;
import reactor.core.publisher.Mono;

public interface ProductExternalPort {
    Mono<ProductInfo> getProductById(Long id);
}