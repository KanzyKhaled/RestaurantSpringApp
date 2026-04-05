package com.spring.boot.resturant.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.spring.boot.resturant.controller.vm.CategoryVm;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ProductDto {

    private Long id;
    @NotBlank(message = "not_empty.name")
    @Size(min = 7, max = 100, message = "size.name")
    private String name;
    @NotBlank(message = "not_empty.image_path")
    private String image;
    @NotBlank(message = "product.desc.not.null")
    private String description;
    @NotNull(message = "product.price.not.null")
    private Double price;
    @NotNull(message = "product.categoryId.not.null")
    private CategoryVm category;

}
