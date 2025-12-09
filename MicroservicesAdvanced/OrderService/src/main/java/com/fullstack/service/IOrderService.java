package com.fullstack.service;

import com.fullstack.entity.Order;


import java.util.List;
import java.util.Optional;

public interface IOrderService {

    Order save(Order order);

    Optional<Order> findById(Long orderId);

    List<Order> findAll();

}
