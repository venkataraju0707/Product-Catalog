package com.example.demo.service;

import com.example.demo.dto.ProductRequest;
import com.example.demo.model.Product;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ProductService {

    Product addProduct(ProductRequest request);

    Page<Product> getAllProducts(int page, int size, String sortBy);

    List<Product> searchByName(String name);

    List<Product> filterByCategory(String category);

    Product updateProduct(String id, ProductRequest request);

    void deleteProduct(String id);

    Product getProductById(String id);
}
