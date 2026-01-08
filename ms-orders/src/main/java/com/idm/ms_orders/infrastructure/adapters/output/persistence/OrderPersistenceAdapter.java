package com.idm.ms_orders.infrastructure.adapters.output.persistence;

import com.idm.ms_orders.domain.model.Order;
import com.idm.ms_orders.domain.model.OrderItem;
import com.idm.ms_orders.domain.ports.out.OrderRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class OrderPersistenceAdapter implements OrderRepositoryPort {

    private final OrderR2dbcRepository orderRepository;
    private final OrderItemR2dbcRepository orderItemRepository;

    @Override
    @Transactional
    public Mono<Order> save(Order order) {
        OrderEntity orderEntity = new OrderEntity(null, order.total());

        return orderRepository.save(orderEntity)
                .flatMap(savedOrder -> {
                    List<OrderItemEntity> itemEntities = order.items().stream()
                            .map(item -> new OrderItemEntity(
                                    null,
                                    savedOrder.getId(),
                                    item.productId(),
                                    item.quantity(),
                                    item.subtotal()
                            ))
                            .collect(Collectors.toList());

                    return orderItemRepository.saveAll(itemEntities)
                            .collectList()
                            .map(savedItems -> {
                                List<OrderItem> domainItems = savedItems.stream()
                                        .map(i -> new OrderItem(i.getProductId(), i.getQuantity(), i.getSubtotal()))
                                        .collect(Collectors.toList());
                                return new Order(savedOrder.getId(), domainItems, savedOrder.getTotal());
                            });
                });
    }

    @Override
    public Flux<Order> findAll() {
        return orderRepository.findAll()
                .flatMap(orderEntity ->
                        orderItemRepository.findAllByOrderId(orderEntity.getId())
                                .collectList()
                                .map(itemEntities -> {
                                    List<OrderItem> domainItems = itemEntities.stream()
                                            .map(i -> new OrderItem(i.getProductId(), i.getQuantity(), i.getSubtotal()))
                                            .collect(Collectors.toList());
                                    return new Order(orderEntity.getId(), domainItems, orderEntity.getTotal());
                                })
                );
    }
}