package com.spring.boot.resturant.repo;

import com.spring.boot.resturant.model.Role;
import com.spring.boot.resturant.model.RoleCode;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface RoleRepo extends JpaRepository<Role, Long> {
    List<Role> findAllByOrderByIdAsc();
    Optional<Role> findByCode(RoleCode code);
}
