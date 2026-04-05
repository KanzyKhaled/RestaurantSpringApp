package com.spring.boot.resturant.service;


import com.spring.boot.resturant.dto.OrderDto;
import com.spring.boot.resturant.dto.OrderRequestDto;

import java.util.List;

public interface OrderService {
    OrderDto createOrder(OrderRequestDto dto);
    List<OrderDto> getOrdersByUserId(Long userId);

}

