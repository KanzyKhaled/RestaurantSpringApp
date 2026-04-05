package com.spring.boot.resturant.mapper;

import com.spring.boot.resturant.dto.OrderDto;
import com.spring.boot.resturant.model.Order;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = {ProductMapper.class})
public interface OrderMapper {
    @Mapping(source = "products", target = "products")
    OrderDto toOrderDto(Order order);

    @Mapping(source = "products", target = "products")
    Order toOrder(OrderDto orderDto);
}
