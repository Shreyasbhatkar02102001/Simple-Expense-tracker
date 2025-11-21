package com.tracker.expense_tracker_app.mapper;

import com.tracker.expense_tracker_app.dto.CategoryDto;
import com.tracker.expense_tracker_app.entity.Category;

public class CategoryMapper {

    // map category entity to categoryDto
    public static CategoryDto mapToCategoryDto(Category category) {
        return new CategoryDto(
                    category.getId(),
                    category.getName()
        );
    }

    // map categoryDto to category entity
    public static Category mapToCategory(CategoryDto categoryDto) {
        return new Category(
                categoryDto.id(),
                categoryDto.name()
        );
    }
}
