package com.spring.boot.resturant.service;

import com.spring.boot.resturant.dto.RoleDto;

import java.util.List;

public interface RoleService {
    List<RoleDto> getAllRoles();
    RoleDto getRoleById(Long id);
    RoleDto createRole(RoleDto dto);
}
