package com.spring.boot.resturant.service.impl;

import com.spring.boot.resturant.controller.vm.ProductResponseVm;
import com.spring.boot.resturant.dto.ProductDto;
import com.spring.boot.resturant.mapper.ProductMapper;
import com.spring.boot.resturant.model.Product;
import com.spring.boot.resturant.repo.ProductRepo;
import com.spring.boot.resturant.service.ProductService;
import jakarta.transaction.SystemException;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.data.domain.Pageable;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService {

    private final ProductRepo repository;
    private final ProductMapper mapper;
    @Autowired
    public ProductServiceImpl(ProductRepo repository, ProductMapper mapper)
    {
        this.repository = repository;
        this.mapper = mapper;
    }
    //List
//
//    @Override
//    public List<ProductDto> getAllProducts() {
//        try {
//            List<Product> result = repository.findAllByOrderByNameAsc();
//            if (result.isEmpty()) {
//                throw new SystemException("products.not.found");
//            }
//            return result.stream().map(mapper::toProductDto)
//                    .collect(Collectors.toList());
//        } catch (SystemException e) {
//            throw new RuntimeException(e.getMessage());
//        }
//    }
//
    @Override
    public ProductResponseVm getAllProducts(int page, int size) {
        try {
            Pageable pageable = getPageable(page, size);
            Page<Product> result = repository.findAllByOrderByIdAsc(pageable);
            if (result.isEmpty()) {
                throw new SystemException("products.not.found");
            }
            return new ProductResponseVm(
                    result.getContent().stream().map(mapper::toProductDto).toList(),
                    result.getTotalElements()
            );
        } catch (SystemException e) {
            throw new RuntimeException(e.getMessage());
        }
    }


    @Override
    public ProductResponseVm searchProducts(String key, int page, int size) {
        Pageable pageable = getPageable(page, size);
        Page<Product> result = repository.searchByNameOrDesc(key, pageable);
        return new ProductResponseVm(
                result.getContent().stream().map(mapper::toProductDto).toList(),
                result.getTotalElements()
        );
    }

    @Override
    public ProductResponseVm getProductsByCategoryId(Long categoryId, int page, int size) {
        Pageable pageable = getPageable(page, size);
        Page<Product> result = repository.findByCategoryId(categoryId, pageable);
        return new ProductResponseVm(
                result.getContent().stream().map(mapper::toProductDto).toList(),
                result.getTotalElements()
        );
    }




    @Override
    public ProductDto getProductById(Long id) {
        try {
            Optional<Product> product = repository.findById(id);
            if (product.isEmpty()) {
                throw new SystemException("product.not.found");
            }
            return mapper.toProductDto(product.get());

        } catch (SystemException e) {
            throw new RuntimeException(e.getMessage());
        }
    }


    //Create
    @Override
    public ProductDto createProduct(ProductDto productDto) {
        try {
            if (Objects.nonNull(productDto.getId())) {
                throw new SystemException("id.must_be.null");
            }
            Product product = mapper.toProduct(productDto);
            Product saved = repository.save(product);
            return mapper.toProductDto(saved);
        }catch (SystemException e){
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public List<ProductDto> createListOfProduct(List<ProductDto> productDtoList) {
        try {
            if (productDtoList.isEmpty()) {
                throw new SystemException("error.empty.list.product");
            }
            List<Product> products = productDtoList.stream().map(mapper::toProduct).toList();
            products = repository.saveAll(products);
            return products.stream().map(mapper::toProductDto).toList();
        }catch (SystemException e){
            throw new RuntimeException(e.getMessage());
        }
    }


    //Update
    @Override
    public ProductDto updateProduct(ProductDto productDto) {
        try {
            if (Objects.isNull(productDto.getId())) {
                throw new SystemException("id.must_not_be.null");
            }
            Product product = mapper.toProduct(productDto);
            product = repository.save(product);
            return mapper.toProductDto(product);
        }catch (SystemException e)
        {
            throw new RuntimeException(e.getMessage());
        }
    }



    @Override
    public List<ProductDto> updateListOfProduct(List<ProductDto> productDtoList) {
        try {
            if (productDtoList.isEmpty()) {
                throw new SystemException("error.empty.list.product");
            }
             List<Product> products = productDtoList.stream().map(mapper::toProduct).toList();
             products = repository.saveAll(products);
             return products.stream().map(mapper::toProductDto).toList();
        }catch (SystemException e)
        {
            throw new RuntimeException(e.getMessage());
        }
    }


    //Delete
    @Override
    public void deleteProductById(Long id) {
        try {
            if (Objects.isNull(id)) {
                throw new SystemException("id.must_be.not_null");
            }
             getProductById(id);
             repository.deleteById(id);
        }catch (SystemException e)
        {
            throw new RuntimeException(e.getMessage());
        }
    }

    @Override
    public void deleteProductListByIds(List<Long> ids) {
        try {
            if (ids.isEmpty()) {
                throw new SystemException("error.empty.list.product");
            }
            repository.deleteAllById(ids);
        } catch (Exception e) {
            throw new RuntimeException(e.getMessage());
        }
    }


     private static Pageable getPageable(int page, int size){
        try{
            if(page < 1){
                throw new SystemException("error.min.one.page");
            }
            return PageRequest.of(page-1, size);
        } catch (SystemException e){
            throw new RuntimeException(e.getMessage());
        }
     }


}
