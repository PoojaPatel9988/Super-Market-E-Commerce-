package com.example.superMarketComplete.service;

import com.example.superMarketComplete.dto.ProductDTO;

import org.springframework.data.domain.Page;

public interface ProductService {
    ProductDTO createProduct(ProductDTO dto);
    ProductDTO updateProduct(Long id, ProductDTO dto);
    ProductDTO getProduct(Long id);
    Page<ProductDTO> listProducts(int page, int size);
    Page<ProductDTO> listByCategory(Long categoryId, int page, int size);
    void deleteProduct(Long id);
}

