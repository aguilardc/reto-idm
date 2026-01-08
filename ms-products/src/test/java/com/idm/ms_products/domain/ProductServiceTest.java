package com.idm.ms_products.domain;

import com.idm.ms_products.application.service.ProductService;
import com.idm.ms_products.domain.model.Product;
import com.idm.ms_products.domain.ports.out.ProductRepositoryPort;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.math.BigDecimal;

import static org.mockito.Mockito.when;
import static org.mockito.ArgumentMatchers.anyLong;

@ExtendWith(MockitoExtension.class) // Habilita Mockito con JUnit 5 [cite: 10, 23]
class ProductServiceTest {

    @Mock
    private ProductRepositoryPort productRepositoryPort; // Mockeamos el puerto de salida (Hexagonal)

    @InjectMocks
    private ProductService productService; // Inyectamos el mock en nuestro servicio

    @Test
    @DisplayName("Debe retornar un Flux de productos cuando existen en repositorio")
    void shouldReturnAllProducts() {
        // Arrange (Preparar datos)
        Product product1 = new Product(1L, "Laptop", new BigDecimal("1500.00"), 10);
        Product product2 = new Product(2L, "Mouse", new BigDecimal("25.00"), 50);

        // Simulamos que el repositorio responde con un flujo reactivo [cite: 16]
        when(productRepositoryPort.findAll()).thenReturn(Flux.just(product1, product2));

        // Act (Ejecutar)
        Flux<Product> result = productService.getAllProducts();

        // Assert (Verificar comportamiento reactivo con StepVerifier)
        StepVerifier.create(result)
                .expectNext(product1)
                .expectNext(product2)
                .verifyComplete();
    }

    @Test
    @DisplayName("Debe retornar un Mono con error cuando el producto no existe")
    void shouldReturnErrorWhenProductNotFound() {
        // Arrange
        when(productRepositoryPort.findById(anyLong())).thenReturn(Mono.empty());

        // Act
        Mono<Product> result = productService.getProductById(99L);

        // Assert [cite: 14, 19]
        StepVerifier.create(result)
                .expectErrorMessage("Product not found") // Esperamos una excepción controlada
                .verify();
    }
}