package com.spring.boot.resturant.controller;

import com.spring.boot.resturant.dto.UserDto;
import com.spring.boot.resturant.mapper.UserMapper;
import com.spring.boot.resturant.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {
    private final UserService service;
    private final UserMapper mapper;

    @Autowired
    public UserController(UserService service, UserMapper mapper){
        this.service= service;
        this.mapper = mapper;
    }
    @GetMapping
    public List<UserDto> getAll() {
        return service.getAllUsers();
    }

    @GetMapping("/{id}")
    public UserDto getById(@PathVariable Long id) {
        return service.getUserById(id);
    }

    @GetMapping("/{username}")
    public UserDto getByUserName(@PathVariable String username){
        return service.getUserByUserName(username);
    }

    @PostMapping
    public UserDto create(@RequestBody @Valid UserDto dto) {
        return service.createUser(dto);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.deleteUser(id);
    }
}

