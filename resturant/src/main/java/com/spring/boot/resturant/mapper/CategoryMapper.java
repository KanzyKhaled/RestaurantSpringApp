package com.spring.boot.resturant.mapper;

import com.spring.boot.resturant.controller.vm.CategoryVm;
import com.spring.boot.resturant.dto.CategoryDto;
import com.spring.boot.resturant.model.Category;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CategoryMapper {
    CategoryMapper CATEGORY_MAPPER = Mappers.getMapper(CategoryMapper.class);
    Category toCategory(CategoryDto categoryDto);
    @Mapping(target = "products", ignore = true)
    CategoryDto toCategoryDto(Category category);

    CategoryVm toCategoryVm(Category category);
    @Mapping(target = "products", ignore = true)
    Category toCategory(CategoryVm vm);


    List<Category> toCategoryList (List<CategoryDto> categories);
    List<CategoryDto> toCategoryDtoList(List<Category> categoryDtos);
}
