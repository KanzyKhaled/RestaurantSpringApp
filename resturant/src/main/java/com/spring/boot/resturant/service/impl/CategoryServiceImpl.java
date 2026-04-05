package com.spring.boot.resturant.service.impl;

import com.spring.boot.resturant.dto.CategoryDto;
import com.spring.boot.resturant.mapper.CategoryMapper;
import com.spring.boot.resturant.mapper.ProductMapper;
import com.spring.boot.resturant.model.Category;
import com.spring.boot.resturant.model.Product;
import com.spring.boot.resturant.repo.CategoryRepo;
import com.spring.boot.resturant.service.CategoryService;
import jakarta.transaction.SystemException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;


@Service
public class CategoryServiceImpl implements CategoryService {


    private final CategoryRepo repository;
    private final CategoryMapper mapper;
    @Autowired
    public CategoryServiceImpl(CategoryRepo repository, CategoryMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    //List
    @Override
    public List<CategoryDto> getAllCategories() {
        try{
            List<Category> result = repository.findAllByOrderByNameAsc();
            if (result.isEmpty()) {
                throw new SystemException("error.empty.list.category");
            }
            return repository.findAllByOrderByNameAsc().stream()
                    .map(mapper::toCategoryDto)
                    .collect(Collectors.toList());
        }catch (SystemException e) {
            throw new RuntimeException(e.getMessage());
        }

    }

    @Override
    public CategoryDto getCategoryById(Long id) {
        try {
            if (Objects.isNull(id)) {
                throw new SystemException("id.must_be.not_null");
            }
            Optional<Category> result = repository.findById(id);
            if (result.isEmpty()) {
                throw new SystemException("category.not.found");
            }
            return mapper.toCategoryDto(result.get());
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }



    }


    //Create
    @Override
    public CategoryDto createCategory(CategoryDto categoryDto) {
        try {
            if (Objects.nonNull(categoryDto.getId())) {
                throw new SystemException("id.must_be.null");
            }
            Category category = mapper.toCategory(categoryDto);
            Category saved = repository.save(category);
            return mapper.toCategoryDto(saved);
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }


    @Override
    public List<CategoryDto> createListOfCategory(List<CategoryDto> categoryDtoList) {
        try {
            if (categoryDtoList.isEmpty()) {
                throw new SystemException("error.empty.list.category");
            }
                List<Category> categories = categoryDtoList.stream().map(mapper::toCategory).toList();
                List<Category> saved = repository.saveAll(categories);
                return saved.stream().map(mapper::toCategoryDto).toList();
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }


    //Update
    @Override
    public CategoryDto updateCategory(CategoryDto categoryDto) {
        try {
            if (Objects.isNull(categoryDto.getId())) {
                throw new SystemException("id.must_not_be.null");
            }
            Category category = mapper.toCategory(categoryDto);
            category = repository.save(category);
            return  mapper.toCategoryDto(category);
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public List<CategoryDto> updateListOfCategory(List<CategoryDto> categoryDtoList) {
        try {
            if (categoryDtoList.isEmpty()) {
                throw new SystemException("error.empty.list.category");
            }
            List<Category> categories = categoryDtoList.stream().map(mapper::toCategory).toList();
            categories = repository.saveAll(categories);
            return categories.stream().map(mapper::toCategoryDto).toList();
        }catch (SystemException e)
        {
            throw new RuntimeException(e.getMessage());
        }
    }


    //Delete
    @Override
    public void deleteCategoryById(Long id) {
        try {
            if (Objects.isNull(id)) {
                throw new SystemException("id.must_be.not_null");
            }
            getCategoryById(id);
            repository.deleteById(id);
        }catch (SystemException e)
        {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public void deleteCategoryListByIds(List<Long> ids) {
        try {
            if (ids.isEmpty()) {
                throw new SystemException("error.empty.list.category");
            }
             repository.deleteAllById(ids);
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }
}
