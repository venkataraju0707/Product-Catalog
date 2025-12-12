package com.example.demo.controller;

import com.example.demo.dto.ProductRequest;
import com.example.demo.dto.ProductResponse;
import com.example.demo.model.Product;
import com.example.demo.service.ProductService;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

     
    @PostMapping
    public ProductResponse addProduct(@Valid @RequestBody ProductRequest request) {
        Product saved = productService.addProduct(request);
        return ProductResponse.fromEntity(saved);
    }

     
    @GetMapping
    public ResponseEntity<Map<String, Object>> getProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "name") String sortBy
    ) {

        Page<Product> productPage = productService.getAllProducts(page, size, sortBy);

        Map<String, Object> response = new HashMap<>();
        response.put("products", productPage.getContent()
                .stream()
                .map(ProductResponse::fromEntity)
                .collect(Collectors.toList()));
        response.put("currentPage", productPage.getNumber());
        response.put("totalItems", productPage.getTotalElements());
        response.put("totalPages", productPage.getTotalPages());

        return ResponseEntity.ok(response);
    }

    
    @GetMapping("/search")
    public List<ProductResponse> search(@RequestParam String name) {
        return productService.searchByName(name)
                .stream()
                .map(ProductResponse::fromEntity)
                .collect(Collectors.toList());
    }

     
    @GetMapping("/category/{category}")
    public List<ProductResponse> filterByCategory(@PathVariable String category) {
        return productService.filterByCategory(category)
                .stream()
                .map(ProductResponse::fromEntity)
                .collect(Collectors.toList());
    }

     
    @GetMapping("/{id}")
    public ProductResponse getOne(@PathVariable String id) {
        Product product = productService.getProductById(id);
        return ProductResponse.fromEntity(product);
    }

     
    @PutMapping("/{id}")
    public ProductResponse update(@PathVariable String id,
                                  @Valid @RequestBody ProductRequest request) {

        Product updated = productService.updateProduct(id, request);
        return ProductResponse.fromEntity(updated);
    }

     
    @DeleteMapping("/{id}")
    public String delete(@PathVariable String id) {
        productService.deleteProduct(id);
        return "Product deleted successfully";
    }
}
