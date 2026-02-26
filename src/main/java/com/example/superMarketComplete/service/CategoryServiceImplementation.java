package com.example.superMarketComplete.service;

import java.util.List;

import java.util.Optional;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.superMarketComplete.dto.CategoryDTO;
import com.example.superMarketComplete.dto.CategoryResponse;
import com.example.superMarketComplete.exception.NotFoundException;
import com.example.superMarketComplete.model.Category;
import com.example.superMarketComplete.repo.CategoryRepository;

@Service
public class CategoryServiceImplementation implements CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private ModelMapper modelMapper;

    @Override
    public CategoryResponse getCategories(int pageNumber, int size) {
        Pageable pageRequest = PageRequest.of(pageNumber, size, Sort.by("categoryName").ascending());
        Page<Category> categories = categoryRepository.findAll(pageRequest);

        List<CategoryDTO> convertedCategories = categories.stream()
                .map(cat -> modelMapper.map(cat, CategoryDTO.class))
                .collect(Collectors.toList());

        CategoryResponse categoryResponse = new CategoryResponse();
        categoryResponse.setContent(convertedCategories);
        categoryResponse.setTotalElement(categories.getTotalElements());
        categoryResponse.setTotalPages(categories.getTotalPages());
        categoryResponse.setNumber(categories.getNumber());
        categoryResponse.setSize(categories.getSize());
        categoryResponse.setTotalNumberOfElements(categories.getNumberOfElements());
        categoryResponse.setIslastPage(categories.isLast());
        return categoryResponse;
    }

    @Override
    @Transactional
    public CategoryDTO addCategory(CategoryDTO categoryDTO) {
        Category category = modelMapper.map(categoryDTO, Category.class);
        category = categoryRepository.save(category);
        return modelMapper.map(category, CategoryDTO.class);
    }

    @Override
    public Category getCategory(Long categoryId) {
        return categoryRepository.findById(categoryId)
                .orElseThrow(() -> new NotFoundException("Category not found."));
    }

    @Override
    @Transactional
    public CategoryDTO updateCategory(Long categoryId, CategoryDTO categoryDTO) {
        Category existing = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new NotFoundException("Category not found."));
        existing.setCategoryName(categoryDTO.getCategoryName());
        existing = categoryRepository.save(existing);
        return modelMapper.map(existing, CategoryDTO.class);
    }

    @Override
    @Transactional
    public CategoryDTO deleteCategory(Long categoryId) {
        Category existing = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new NotFoundException("Category not found."));
        CategoryDTO dto = modelMapper.map(existing, CategoryDTO.class);
        categoryRepository.delete(existing);
        return dto;
    }
}
