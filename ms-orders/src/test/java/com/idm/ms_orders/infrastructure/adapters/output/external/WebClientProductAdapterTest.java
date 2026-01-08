package com.idm.ms_orders.infrastructure.adapters.output.external;

import com.idm.ms_orders.domain.model.ProductInfo;
import okhttp3.mockwebserver.MockResponse;
import okhttp3.mockwebserver.MockWebServer;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.io.IOException;
import java.math.BigDecimal;

// Cumple con:  Pruebas de integración para comunicación
class WebClientProductAdapterTest {

    private MockWebServer mockWebServer;
    private WebClientProductAdapter adapter;

    @BeforeEach
    void setUp() throws IOException {
        mockWebServer = new MockWebServer();
        mockWebServer.start();
        // Configuramos el WebClient para que apunte al servidor mock local
        WebClient webClient = WebClient.builder()
                .baseUrl(mockWebServer.url("/").toString())
                .build();
        adapter = new WebClientProductAdapter(webClient);
    }

    @AfterEach
    void tearDown() throws IOException {
        mockWebServer.shutdown();
    }

    @Test
    @DisplayName("Debe obtener información del producto correctamente vía HTTP")
    void shouldGetProductById() {
        // Arrange: Simulamos la respuesta JSON del microservicio de productos
        mockWebServer.enqueue(new MockResponse()
                .setBody("{\"id\":1,\"name\":\"Laptop\",\"price\":1500.00,\"stock\":10}")
                .addHeader("Content-Type", "application/json"));

        // Act
        Mono<ProductInfo> result = adapter.getProductById(1L);

        // Assert
        StepVerifier.create(result)
                .expectNextMatches(p -> p.name().equals("Laptop") && p.price().equals(new BigDecimal("1500.00")))
                .verifyComplete();
    }
}