package com.spring.boot.resturant.controller;

import com.spring.boot.resturant.dto.RoleDto;
import com.spring.boot.resturant.service.RoleService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/roles")

public class RoleController {

    private final RoleService service;

    @Autowired
    public RoleController(RoleService service) {
        this.service = service;
    }

    @GetMapping
    public List<RoleDto> getAllRoles() {
        return service.getAllRoles();
    }

    @GetMapping("/{id}")
    public RoleDto getRoleById(@PathVariable Long id) {
        return service.getRoleById(id);
    }

    @PostMapping
    public RoleDto createRole(@RequestBody @Valid RoleDto roleDto) {
        return service.createRole(roleDto);
    }

}