package com.spring.boot.resturant.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.spring.boot.resturant.model.Product;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CategoryDto {
    private Long id;
    @NotBlank(message = "not_empty.name")
    @Size(min = 7, max = 100, message = "size.name")
    private String name;
    @NotBlank(message = "not_empty.image_path")
    private String logo;
    @NotBlank(message = "category.flag.not.null" )
    private String flag;

    private List<ProductDto> products;
}
