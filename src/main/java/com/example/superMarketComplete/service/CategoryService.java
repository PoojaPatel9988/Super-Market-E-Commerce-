package com.example.superMarketComplete.service;

import com.example.superMarketComplete.dto.CategoryDTO;
import com.example.superMarketComplete.dto.CategoryResponse;

public interface CategoryService {
    public CategoryResponse getCategories(int pageNumber, int size);
    public com.example.superMarketComplete.model.Category getCategory(Long categoryId);
    public CategoryDTO addCategory(CategoryDTO categoryDTO);
    public CategoryDTO deleteCategory(Long categoryId);
    public CategoryDTO updateCategory(Long categoryId, CategoryDTO categoryDTO);
}
