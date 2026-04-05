package com.spring.boot.resturant.controller.vm;

import com.spring.boot.resturant.dto.ProductDto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ProductResponseVm {
    private List<ProductDto> products;
    private Long totalProducts;
}
