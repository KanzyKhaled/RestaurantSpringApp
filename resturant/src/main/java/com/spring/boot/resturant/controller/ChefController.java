package com.spring.boot.resturant.controller;

import com.spring.boot.resturant.dto.CategoryDto;
import com.spring.boot.resturant.dto.ChefDto;
import com.spring.boot.resturant.mapper.CategoryMapper;
import com.spring.boot.resturant.service.CategoryService;
import com.spring.boot.resturant.service.ChefService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/chef")
public class ChefController {
    private final ChefService service;
    @Autowired
    public ChefController (ChefService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<ChefDto>> getAllCategories(){
        return ResponseEntity.ok(service.getALlChefs());
    }
}
