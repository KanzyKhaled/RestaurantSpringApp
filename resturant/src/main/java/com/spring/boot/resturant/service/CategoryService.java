package com.spring.boot.resturant.service;

import com.spring.boot.resturant.dto.CategoryDto;

import java.util.List;

public interface CategoryService {
    //Select
    List<CategoryDto> getAllCategories();
    CategoryDto getCategoryById(Long id);
    //Save
    CategoryDto createCategory (CategoryDto categoryDto);
    List<CategoryDto> createListOfCategory (List<CategoryDto> categoryDtoList);
    //Update
    CategoryDto updateCategory (CategoryDto categoryDto);
    List<CategoryDto> updateListOfCategory(List<CategoryDto> categoryDtoList);
    //Delete
    void deleteCategoryById (Long id);
    void deleteCategoryListByIds (List<Long> ids);

}
