package com.example.superMarketComplete.service;

import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.superMarketComplete.dto.ProductDTO;
import com.example.superMarketComplete.exception.NotFoundException;
import com.example.superMarketComplete.model.Product;
import com.example.superMarketComplete.repo.ProductRepository;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired ProductRepository productRepository;
    @Autowired ModelMapper modelMapper;

    @Override
    @Transactional
    public ProductDTO createProduct(ProductDTO dto) {
        Product p = modelMapper.map(dto, Product.class);
        p = productRepository.save(p);
        return modelMapper.map(p, ProductDTO.class);
    }

    @Override
    public ProductDTO updateProduct(Long id, ProductDTO dto) {
        Product existing = productRepository.findById(id).orElseThrow(() -> new NotFoundException("Product not found"));
        existing.setTitle(dto.getTitle());
        existing.setDescription(dto.getDescription());
        existing.setPrice(dto.getPrice());
        existing.setStockQuantity(dto.getStockQuantity());
        existing = productRepository.save(existing);
        return modelMapper.map(existing, ProductDTO.class);
    }

    @Override
    public ProductDTO getProduct(Long id) {
        Product p = productRepository.findById(id).orElseThrow(() -> new NotFoundException("Product not found"));
        return modelMapper.map(p, ProductDTO.class);
    }

    @Override
    public Page<ProductDTO> listProducts(int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Product> p = productRepository.findAll(pageable);
        return p.map(prod -> modelMapper.map(prod, ProductDTO.class));
    }

    @Override
    public Page<ProductDTO> listByCategory(Long categoryId, int page, int size) {
        Pageable pageable = PageRequest.of(page, size);
        Page<Product> p = productRepository.findByCategory_CategoryId(categoryId, pageable);
        return p.map(prod -> modelMapper.map(prod, ProductDTO.class));
    }

    @Override
    public void deleteProduct(Long id) {
        Product p = productRepository.findById(id).orElseThrow(() -> new NotFoundException("Product not found"));
        productRepository.delete(p);
    }
}

