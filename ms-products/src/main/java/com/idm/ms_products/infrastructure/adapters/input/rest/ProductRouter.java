package com.idm.ms_products.infrastructure.adapters.input.rest;

import com.idm.ms_products.domain.model.Product;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.enums.ParameterIn;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springdoc.core.annotations.RouterOperation;
import org.springdoc.core.annotations.RouterOperations;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.MediaType;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.GET;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class ProductRouter {
    @Bean
    @RouterOperations({
            @RouterOperation(
                    path = "/api/products",
                    produces = {MediaType.APPLICATION_JSON_VALUE},
                    method = RequestMethod.GET,
                    beanClass = ProductHandler.class,
                    beanMethod = "getAllProducts",
                    operation = @Operation(
                            operationId = "getAllProducts",
                            summary = "Listar todos los productos",
                            description = "Devuelve una lista completa de productos disponibles. Ideal para catálogos.",
                            responses = {
                                    @ApiResponse(
                                            responseCode = "200",
                                            description = "Operación exitosa. Retorna un array JSON.",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                                    array = @ArraySchema(schema = @Schema(implementation = Product.class))
                                            )
                                    ),
                                    @ApiResponse(responseCode = "500", description = "Error interno del servidor")
                            }
                    )
            ),
            @RouterOperation(
                    path = "/api/products/{id}",
                    produces = {MediaType.APPLICATION_JSON_VALUE},
                    method = RequestMethod.GET,
                    beanClass = ProductHandler.class,
                    beanMethod = "getById",
                    operation = @Operation(
                            operationId = "getById",
                            summary = "Obtener detalle de un producto por ID",
                            description = "Busca un producto específico por su identificador único numérico.",
                            parameters = {
                                    @Parameter(
                                            name = "id",
                                            description = "ID único del producto a buscar",
                                            required = true,
                                            in = ParameterIn.PATH,
                                            example = "1"
                                    )
                            },
                            responses = {
                                    @ApiResponse(
                                            responseCode = "200",
                                            description = "Producto encontrado exitosamente",
                                            content = @Content(
                                                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                                                    schema = @Schema(implementation = Product.class)
                                            )
                                    ),
                                    @ApiResponse(
                                            responseCode = "404",
                                            description = "Producto no encontrado",
                                            content = @Content
                                    ),
                                    @ApiResponse(
                                            responseCode = "400",
                                            description = "ID inválido (formato incorrecto)",
                                            content = @Content
                                    )
                            }
                    )
            )
    })
    public RouterFunction<ServerResponse> productRoutes(ProductHandler handler) {
        return route(GET("/api/products"), handler::getAllProducts)
                .andRoute(GET("/api/products/{id}"), handler::getById);
    }
}
