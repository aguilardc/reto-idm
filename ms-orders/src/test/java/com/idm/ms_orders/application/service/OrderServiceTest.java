package com.idm.ms_orders.application.service;

import com.idm.ms_orders.domain.model.Order;
import com.idm.ms_orders.domain.model.OrderItem;
import com.idm.ms_orders.domain.model.ProductInfo;
import com.idm.ms_orders.domain.ports.out.OrderRepositoryPort;
import com.idm.ms_orders.domain.ports.out.ProductExternalPort;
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
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OrderServiceTest {

    @Mock
    private ProductExternalPort productExternalPort; // Simularemos la llamada HTTP

    @Mock
    private OrderRepositoryPort orderRepository;

    @InjectMocks
    private OrderService orderService;

    @Test
    @DisplayName("Debe crear orden si hay stock suficiente")
    void shouldCreateOrderWhenStockIsSufficient() {
        // Arrange
        Long productId = 1L;
        Integer quantity = 2;
        BigDecimal price = new BigDecimal("100.00");

        // Simulamos que el micro de productos responde que SÍ existe y tiene stock (10)
        ProductInfo productMock = new ProductInfo(productId, "Laptop", price, 10);
        when(productExternalPort.getProductById(productId)).thenReturn(Mono.just(productMock));

        // Simulamos el guardado en BD
        when(orderRepository.save(any(Order.class))).thenAnswer(invocation -> Mono.just(invocation.getArgument(0)));

        // Act
        Mono<Order> result = orderService.createOrder(productId, quantity);

        // Assert
        StepVerifier.create(result)
                .expectNextMatches(order ->
                        order.total().equals(new BigDecimal("200.00")) // 100 * 2 = 200
                                && order.items().get(0).productId().equals(productId)
                )
                .verifyComplete();
    }

    @Test
    @DisplayName("Debe lanzar error si no hay stock")
    void shouldFailWhenStockIsInsufficient() {
        // Arrange
        Long productId = 1L;
        Integer quantity = 20; // Pedimos 20

        // El producto solo tiene 10 en stock
        ProductInfo productMock = new ProductInfo(productId, "Laptop", new BigDecimal("100"), 10);
        when(productExternalPort.getProductById(productId)).thenReturn(Mono.just(productMock));

        // Act
        Mono<Order> result = orderService.createOrder(productId, quantity);

        // Assert
        StepVerifier.create(result)
                .expectErrorMessage("Stock insuficiente")
                .verify();

        // Verificamos que NUNCA se llamó al repositorio para guardar
        verify(orderRepository, never()).save(any());
    }

    @Test
    @DisplayName("Debe listar todas las órdenes con sus items")
    void shouldReturnAllOrders() {
        // Arrange
        Order orderMock = new Order(1L, List.of(new OrderItem(1L, 2, new BigDecimal("50.00"))), new BigDecimal("50.00"));
        when(orderRepository.findAll()).thenReturn(Flux.just(orderMock));

        // Act
        Flux<Order> result = orderService.getAllOrders();

        // Assert
        StepVerifier.create(result)
                .expectNext(orderMock)
                .verifyComplete();
    }
}