package com.idm.ms_orders.infrastructure.adapters.output.external;

import com.idm.ms_orders.domain.model.ProductInfo;
import com.idm.ms_orders.domain.ports.out.ProductExternalPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class WebClientProductAdapter implements ProductExternalPort {

    private final WebClient webClient;

    @Override
    public Mono<ProductInfo> getProductById(Long id) {
        return webClient.get()
                .uri("/api/products/{id}", id)
                .retrieve()
                .bodyToMono(ProductInfo.class)
                .onErrorResume(e -> Mono.empty());
    }
}