package com.spring.boot.resturant.controller;

import com.spring.boot.resturant.dto.UserDetailsDto;
import com.spring.boot.resturant.service.UserDetailsService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/user-details")

public class UserDetailsController {

    private final UserDetailsService service;

    @Autowired
    public UserDetailsController(UserDetailsService service)
    {
        this.service=service;
    }
    @GetMapping("/user/{userId}")
    public UserDetailsDto getByUserId(@PathVariable Long userId) {
        return service.getByUserId(userId);
    }

    @PostMapping
    public UserDetailsDto saveUserDetails(@RequestBody @Valid UserDetailsDto dto) {
        return service.save(dto);
    }
}
