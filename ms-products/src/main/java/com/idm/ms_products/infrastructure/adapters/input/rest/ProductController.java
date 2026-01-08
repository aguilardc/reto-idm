//package com.idm.ms_products.infrastructure.adapters.input.rest;
//
//import com.idm.ms_products.application.service.ProductService;
//import com.idm.ms_products.domain.model.Product;
//import lombok.RequiredArgsConstructor;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//import reactor.core.publisher.Flux;
//
//@RestController
//@RequestMapping("/api/products")
//@RequiredArgsConstructor
//public class ProductController {
//    private final ProductService service;
//
//    @GetMapping
//    public Flux<Product> getAll() {
//        return service.getAllProducts();
//    }
//}
