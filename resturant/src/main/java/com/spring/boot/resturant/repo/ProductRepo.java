package com.spring.boot.resturant.repo;

import com.spring.boot.resturant.model.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import org.springframework.data.domain.Pageable;
import java.util.List;

@Repository
public interface ProductRepo extends JpaRepository<Product,Long> {
    Page<Product> findAllByOrderByIdAsc(Pageable pageable);
    Page<Product> findByCategoryId(Long categoryId, Pageable pageable);
    List<Product> findAllByCategoryId(Long id,Pageable pageable);
    List<Product> findAllByOrderByNameAsc();
    List<Product> findByCategoryId(Long categoryId);
    // Add new paged version
    @Query("SELECT p FROM Product p WHERE LOWER(p.name) LIKE LOWER(CONCAT('%', :key, '%')) OR LOWER(p.description) LIKE LOWER(CONCAT('%', :key, '%'))")
    Page<Product> searchByNameOrDesc(@Param("key") String key, Pageable pageable);

    // Keep old non-paged version for backward compatibility
    @Query("SELECT p FROM Product p WHERE LOWER(p.name) LIKE LOWER(CONCAT('%', :key, '%')) OR LOWER(p.description) LIKE LOWER(CONCAT('%', :key, '%'))")
    List<Product> searchByNameOrDesc(@Param("key") String key);


}
