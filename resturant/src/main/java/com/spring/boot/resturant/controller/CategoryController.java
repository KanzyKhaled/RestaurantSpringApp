package com.spring.boot.resturant.controller;

import com.spring.boot.resturant.dto.CategoryDto;
import com.spring.boot.resturant.mapper.CategoryMapper;
import com.spring.boot.resturant.model.Category;
import com.spring.boot.resturant.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/category")
public class CategoryController {
    private final CategoryService service;
    private final CategoryMapper mapper;
    @Autowired
    public CategoryController (CategoryService service,  CategoryMapper mapper) {
        this.service = service;
        this.mapper = mapper;
    }

    @GetMapping
    public ResponseEntity<List<CategoryDto>> getAllCategories(){
        return ResponseEntity.ok(service.getAllCategories());
    }

    @PostMapping("/create-category")
    public  ResponseEntity<CategoryDto> createCategory(@RequestBody @Valid CategoryDto categoryDto){
       CategoryDto saved = service.createCategory(categoryDto);
       return ResponseEntity.status(201).body(saved);

    }

    @PostMapping("/create-categories")
    public  ResponseEntity<List<CategoryDto>> createCategoryList(@RequestBody @Valid List<CategoryDto> categoryDtoList){
        List<CategoryDto> savedList = service.createListOfCategory(categoryDtoList);
        return ResponseEntity.status(201).body(savedList);
    }


    @PutMapping("/update-category")
    public  ResponseEntity<CategoryDto> updateCategory(@RequestBody @Valid  CategoryDto categoryDto)
    {
        CategoryDto saved = service.updateCategory(categoryDto);
        return  ResponseEntity.ok(saved);

    }

    @PutMapping("/update-categories")
    public ResponseEntity<List<CategoryDto>> updateCategories(@RequestBody @Valid List<CategoryDto> categoryDtoList) {
        List<CategoryDto> updatedList = service.updateListOfCategory(categoryDtoList);
        return ResponseEntity.ok(updatedList);
    }

    @DeleteMapping("/delete-category")
    public ResponseEntity<CategoryDto> deleteCategory(@RequestParam Long id){
        service.deleteCategoryById(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/delete-categories")
    public ResponseEntity<List<CategoryDto>> deleteCatgories(@RequestParam List<Long> ids){
        service.deleteCategoryListByIds(ids);
        return ResponseEntity.noContent().build();
    }

}
