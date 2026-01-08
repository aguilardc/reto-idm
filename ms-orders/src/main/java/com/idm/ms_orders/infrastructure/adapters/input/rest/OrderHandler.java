package com.idm.ms_orders.infrastructure.adapters.input.rest;

import com.idm.ms_orders.application.service.OrderService;
import com.idm.ms_orders.domain.model.Order;
import com.idm.ms_orders.infrastructure.adapters.input.rest.dto.ErrorResponse;
import com.idm.ms_orders.infrastructure.adapters.input.rest.dto.OrderRequestDto;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class OrderHandler {

    private final OrderService orderService;

    public Mono<ServerResponse> createOrder(ServerRequest request) {
        return request.bodyToMono(OrderRequestDto.class)
                .flatMap(dto -> orderService.createOrder(dto.productId(), dto.quantity()))
                .flatMap(order -> ServerResponse
                        .status(HttpStatus.CREATED)
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(order))
                .onErrorResume(e -> {
                    ErrorResponse error = new ErrorResponse(
                            HttpStatus.BAD_REQUEST.value(),
                            e.getMessage()
                    );
                    return ServerResponse.badRequest()
                            .contentType(MediaType.APPLICATION_JSON)
                            .bodyValue(error);
                });
    }

    public Mono<ServerResponse> getAllOrders(ServerRequest request) {
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(orderService.getAllOrders(), Order.class);
    }
}