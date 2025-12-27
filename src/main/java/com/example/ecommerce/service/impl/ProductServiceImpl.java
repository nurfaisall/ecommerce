package com.example.ecommerce.service.impl;

import com.example.ecommerce.dto.ProductDTO;
import com.example.ecommerce.entity.Products;
import com.example.ecommerce.service.ProductService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductServiceImpl implements ProductService {
    @Override
    public List<Products> getAllProductList() {
        return List.of();
    }

    @Override
    public Products saveProduct(ProductDTO productDTO) {
        return null;
    }

    @Override
    public void updateStock(Long ProductId, Integer quantity) {

    }
}
