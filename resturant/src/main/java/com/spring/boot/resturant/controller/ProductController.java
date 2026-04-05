package com.spring.boot.resturant.controller;

import com.spring.boot.resturant.controller.vm.ProductResponseVm;
import com.spring.boot.resturant.dto.ProductDto;
import com.spring.boot.resturant.mapper.ProductMapper;
import com.spring.boot.resturant.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product")
public class ProductController {
    private final ProductService service;
    private final ProductMapper mapper;

    @Autowired
    public ProductController(ProductService service,  ProductMapper mapper){
        this.service= service;
        this.mapper = mapper;
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<ProductResponseVm> getAllProducts(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(service.getAllProducts(page, size));
    }

    @GetMapping("/searchByCategoryId/{categoryId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<ProductResponseVm> getProductsByCategoryId(
            @PathVariable Long categoryId,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(service.getProductsByCategoryId(categoryId, page, size));
    }


    @GetMapping("/search")
    @PreAuthorize("hasAnyRole('ADMIN', 'USER')")
    public ResponseEntity<ProductResponseVm> searchProducts(
            @RequestParam String key,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(service.searchProducts(key, page, size));
    }


    @PostMapping("/create-product")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ProductDto> createProduct(@RequestBody @Valid ProductDto productDto){
        ProductDto saved = service.createProduct(productDto);
        return ResponseEntity.status(201).body(saved);
    }

    @PostMapping("/create-products")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<ProductDto>> createProductList(@RequestBody @Valid  List<ProductDto> productDtoList){
        List<ProductDto> savedList = service.createListOfProduct(productDtoList);
        return ResponseEntity.status(201).body(savedList);
    }

    @PutMapping("/update-product")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ProductDto> updateProduct(@RequestBody @Valid ProductDto productDto){
        ProductDto saved = service.updateProduct(productDto);
        return  ResponseEntity.ok(saved);
    }

    @PutMapping("/update-products")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<ProductDto>> updateProducts(@RequestBody @Valid List<ProductDto> productDtoList){
        List<ProductDto> savedList = service.updateListOfProduct(productDtoList);
        return  ResponseEntity.ok(savedList);
    }

    @DeleteMapping("/delete-product")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<ProductDto> deleteProduct(@RequestParam Long id){
        service.deleteProductById(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("delete-products")
    @PreAuthorize("hasRole('ADMIN')")
    public  ResponseEntity<ProductDto> deleteProducts (@RequestParam List<Long> ids){
        service.deleteProductListByIds(ids);
        return ResponseEntity.noContent().build();
    }
}
