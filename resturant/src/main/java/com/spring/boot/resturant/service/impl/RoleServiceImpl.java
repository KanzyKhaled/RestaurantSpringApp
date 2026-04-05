package com.spring.boot.resturant.service.impl;

import com.spring.boot.resturant.dto.RoleDto;
import com.spring.boot.resturant.mapper.RoleMapper;
import com.spring.boot.resturant.model.Role;
import com.spring.boot.resturant.repo.RoleRepo;
import com.spring.boot.resturant.service.RoleService;
import jakarta.transaction.SystemException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class RoleServiceImpl implements RoleService {

    private final RoleRepo repository;
    private final RoleMapper mapper;

    @Autowired
    public RoleServiceImpl(RoleRepo repository, RoleMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Override
    public List<RoleDto> getAllRoles() {
        try {
            List<Role> roles = repository.findAllByOrderByIdAsc();
            if (roles.isEmpty()) throw new SystemException("roles.not.found");
            return roles.stream().map(mapper::toRoleDto).collect(Collectors.toList());
        } catch (SystemException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public RoleDto getRoleById(Long id) {
        try {
            Optional<Role> role = repository.findById(id);
            if (role.isEmpty()) throw new SystemException("role.not.found");
            return mapper.toRoleDto(role.get());
        } catch (SystemException e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public RoleDto createRole(RoleDto dto) {
        try {
            if (Objects.nonNull(dto.getId())) throw new SystemException("id.must_be.null");
            Role role = mapper.toRole(dto);
            return mapper.toRoleDto(repository.save(role));
        } catch (SystemException e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}

