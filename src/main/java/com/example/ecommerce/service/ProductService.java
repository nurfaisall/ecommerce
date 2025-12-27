package com.example.ecommerce.service;

import com.example.ecommerce.dto.ProductDTO;
import com.example.ecommerce.entity.Products;

import java.util.List;

public interface ProductService {
List<Products> getAllProductList();
Products saveProduct(ProductDTO productDTO);
void updateStock(Long ProductId, Integer quantity);
}

