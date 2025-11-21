package com.tracker.expense_tracker_app.service;

import com.tracker.expense_tracker_app.dto.CategoryDto;

import java.util.List;

public interface CatergoryService {

    public CategoryDto createCategory(CategoryDto categoryDto);

    CategoryDto getCategoryDetails(Long id);

    List<CategoryDto> getAllCategories();

    CategoryDto updateCategory(Long id, CategoryDto categoryDto);

    void deleteCategory(Long id);
}
