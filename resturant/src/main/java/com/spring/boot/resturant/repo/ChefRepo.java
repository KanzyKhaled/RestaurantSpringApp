package com.spring.boot.resturant.repo;

import com.spring.boot.resturant.model.Chef;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ChefRepo extends JpaRepository<Chef, Long> {
    List<Chef> findAllByOrderByNameAsc();
}
