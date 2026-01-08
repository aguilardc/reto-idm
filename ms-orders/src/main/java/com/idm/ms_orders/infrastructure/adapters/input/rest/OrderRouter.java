package com.idm.ms_orders.infrastructure.adapters.input.rest;

import com.idm.ms_orders.domain.model.Order;
import com.idm.ms_orders.infrastructure.adapters.input.rest.dto.ErrorResponse;
import com.idm.ms_orders.infrastructure.adapters.input.rest.dto.OrderRequestDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springdoc.core.annotations.RouterOperation;
import org.springdoc.core.annotations.RouterOperations;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.GET;
import static org.springframework.web.reactive.function.server.RequestPredicates.POST;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class OrderRouter {

    @Bean
    @RouterOperations({
            @RouterOperation(
                    path = "/api/orders",
                    produces = {MediaType.APPLICATION_JSON_VALUE},
                    method = RequestMethod.POST,
                    beanClass = OrderHandler.class,
                    beanMethod = "createOrder",
                    operation = @Operation(
                            operationId = "createOrder",
                            summary = "Crear una nueva orden de compra",
                            description = "Valida el stock con el servicio de productos y registra la transacción. Si no hay stock, retorna error.",
                            requestBody = @RequestBody(
                                    description = "Datos requeridos para la orden",
                                    required = true,
                                    content = @Content(
                                            mediaType = "application/json",
                                            schema = @Schema(implementation = OrderRequestDto.class)
                                    )
                            ),
                            responses = {
                                    @ApiResponse(
                                            responseCode = "201",
                                            description = "Orden creada exitosamente",
                                            content = @Content(schema = @Schema(implementation = Order.class))
                                    ),
                                    @ApiResponse(
                                            responseCode = "400",
                                            description = "Error de validación (Stock insuficiente o producto no encontrado)",
                                            content = @Content(schema = @Schema(implementation = ErrorResponse.class))
                                    )
                            }
                    )
            ),
            @RouterOperation(
                    path = "/api/orders",
                    produces = {MediaType.APPLICATION_JSON_VALUE},
                    method = RequestMethod.GET,
                    beanClass = OrderHandler.class,
                    beanMethod = "getAllOrders",
                    operation = @Operation(
                            operationId = "getAllOrders",
                            summary = "Listar historial de órdenes",
                            description = "Obtiene todas las órdenes registradas con sus respectivos ítems y totales.",
                            responses = {
                                    @ApiResponse(
                                            responseCode = "200",
                                            description = "Historial recuperado exitosamente",
                                            content = @Content(
                                                    mediaType = "application/json",
                                                    array = @ArraySchema(schema = @Schema(implementation = Order.class))
                                            )
                                    )
                            }
                    )
            )
    })
    public RouterFunction<ServerResponse> orderRoutes(OrderHandler handler) {
        return route(POST("/api/orders"), handler::createOrder)
                .andRoute(GET("/api/orders"), handler::getAllOrders);
    }
}