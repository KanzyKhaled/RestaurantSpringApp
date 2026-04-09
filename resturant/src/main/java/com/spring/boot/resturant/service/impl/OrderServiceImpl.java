package com.spring.boot.resturant.service.impl;

import com.spring.boot.resturant.dto.OrderDto;
import com.spring.boot.resturant.dto.OrderRequestDto;
import com.spring.boot.resturant.mapper.OrderMapper;
import com.spring.boot.resturant.model.Order;
import com.spring.boot.resturant.model.Product;
import com.spring.boot.resturant.model.User;
import com.spring.boot.resturant.repo.OrderRepo;
import com.spring.boot.resturant.repo.ProductRepo;
import com.spring.boot.resturant.repo.UserRepo;
import com.spring.boot.resturant.service.OrderService;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderServiceImpl implements OrderService {
    private final OrderRepo orderRepo;
    private final ProductRepo productRepo;
    private final UserRepo userRepo;
    private final OrderMapper orderMapper;



    @Autowired
    public OrderServiceImpl( OrderRepo orderRepo,ProductRepo productRepo,UserRepo userRepo, OrderMapper orderMapper){
        this.orderRepo=orderRepo;
        this.productRepo=productRepo;
        this.userRepo = userRepo;
        this.orderMapper = orderMapper;
    }

    @Override
    public OrderDto createOrder(OrderRequestDto orderDto) {
        List<Product> products = productRepo.findAllById(orderDto.getProductIds());
        if (products.isEmpty()) throw new RuntimeException("products.not.found");

        User user = userRepo.findById(orderDto.getUserId())
                .orElseThrow(() -> new RuntimeException("user.not.found"));

        Order order = buildOrder(orderDto, products, user);
        return orderMapper.toOrderDto(orderRepo.save(order));

    }
    @Override
    public List<OrderDto> getOrdersByUserId(Long userId) {
        List<Order> orders = orderRepo.findByUserIdOrderByIdAsc(userId);
        if (orders.isEmpty()) throw new RuntimeException("orders.not.found");
        return orders.stream().map(orderMapper::toOrderDto).toList();
    }


    private Order buildOrder(OrderRequestDto dto, List<Product> products, User user) {
        Order order = new Order();
        order.setCode(dto.getCode());
        order.setProducts(products);
        order.setUser(user);

        //  Calculate on backend
        double totalPrice = products.stream()
                .mapToDouble(Product::getPrice)
                .sum();
        order.setTotalPrice(totalPrice);
        order.setTotalNumber(products.size());

        return order;
    }


}
