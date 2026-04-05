package com.spring.boot.resturant.mapper;

import com.spring.boot.resturant.dto.ProductDto;
import com.spring.boot.resturant.model.Product;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

import java.util.List;

@Mapper(componentModel = "spring", uses = {CategoryMapper.class})
public interface ProductMapper {
    ProductMapper PRODUCT_MAPPER = Mappers.getMapper(ProductMapper.class);
    @Mapping(source = "category", target = "category")

    Product toProduct(ProductDto productDto);

    @Mapping(source = "category", target = "category")
    ProductDto toProductDto(Product product);

    List<Product> toProductList(List<ProductDto> productDtos);
    List<ProductDto> toProductDtoList(List<Product> products);


}
