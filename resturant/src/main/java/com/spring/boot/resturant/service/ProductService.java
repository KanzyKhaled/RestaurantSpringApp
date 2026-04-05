package com.spring.boot.resturant.service;


import com.spring.boot.resturant.controller.vm.ProductResponseVm;
import com.spring.boot.resturant.dto.ProductDto;

import java.util.List;
import java.util.Optional;

public interface ProductService {

    //Select
    //List<ProductDto> getAllProducts();
    ProductResponseVm getAllProducts(int page, int size);
    ProductDto getProductById(Long id);
    ProductResponseVm getProductsByCategoryId(Long categoryId,int page, int size);
    //Save
    ProductDto createProduct (ProductDto productDto);
    List<ProductDto> createListOfProduct (List<ProductDto> productDtoList);
    //Update
    ProductDto updateProduct (ProductDto productDto);
    List<ProductDto> updateListOfProduct(List<ProductDto> productDtoList);
    //Delete
    void deleteProductById (Long id);
    void deleteProductListByIds (List<Long> ids);

    //List<ProductDto> searchProducts(String key);
    ProductResponseVm searchProducts(String key,int page, int size);
}
