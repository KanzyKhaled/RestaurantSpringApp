package com.spring.boot.resturant.repo;

import com.spring.boot.resturant.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface OrderRepo extends JpaRepository<Order,Long> {
    List<Order> findByUserIdOrderByIdAsc(Long userId);

}
