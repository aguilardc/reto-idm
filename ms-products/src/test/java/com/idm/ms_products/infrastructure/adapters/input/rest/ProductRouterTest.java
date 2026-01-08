package com.idm.ms_products.infrastructure.adapters.input.rest;

import com.idm.ms_products.application.service.ProductService;
import com.idm.ms_products.domain.model.Product;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.WebFluxTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Flux;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

@WebFluxTest(controllers = {ProductRouter.class, ProductHandler.class})
@ExtendWith(MockitoExtension.class)
class ProductRouterTest {

    @Autowired
    private WebTestClient webTestClient;

    @MockitoBean
    private ProductService productService;

    @Test
    @DisplayName("GET /api/products - Debe retornar lista de productos y status 200")
    void shouldReturnProducts() {
        // Arrange
        Product p1 = new Product(1L, "Test P1", new BigDecimal("100"), 10);
        when(productService.getAllProducts()).thenReturn(Flux.just(p1));

        // Act & Assert
        webTestClient.get()
                .uri("/api/products")
                .accept(MediaType.APPLICATION_JSON)
                .exchange()
                .expectStatus().isOk()
                .expectBodyList(Product.class)
                .hasSize(1)
                .consumeWith(response -> {
                    Product product = response.getResponseBody().get(0);
                    assertThat(product.name()).isEqualTo("Test P1");
                    assertThat(product.price()).isEqualTo(new BigDecimal("100"));
                });
    }
}