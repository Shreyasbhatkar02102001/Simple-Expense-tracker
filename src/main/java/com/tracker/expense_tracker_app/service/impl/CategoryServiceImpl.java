package com.tracker.expense_tracker_app.service.impl;

import com.tracker.expense_tracker_app.dto.CategoryDto;
import com.tracker.expense_tracker_app.entity.Category;
import com.tracker.expense_tracker_app.exception.CategoryException;
import com.tracker.expense_tracker_app.exception.ResourceNotFoundException;
import com.tracker.expense_tracker_app.mapper.CategoryMapper;
import com.tracker.expense_tracker_app.repository.CategoryRepository;
import com.tracker.expense_tracker_app.service.CatergoryService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@AllArgsConstructor
@Service
public class CategoryServiceImpl implements CatergoryService {

    private CategoryRepository categoryRepository;

//    public CategoryServiceImpl(CategoryRepository categoryRepository){
//        this.categoryRepository = categoryRepository;
//    }

    @Override
    public CategoryDto createCategory(CategoryDto categoryDto) {
        // map dto to category entity
        Category category = CategoryMapper.mapToCategory(categoryDto);
        // save entity in db
        Category savedCategory = categoryRepository.save(category);
        // map category entity to dto
        return CategoryMapper.mapToCategoryDto(savedCategory);
    }

    @Override
    public CategoryDto getCategoryDetails(Long id) {

        Category getCategory = categoryRepository.findById(id)
                                         .orElseThrow(()-> new ResourceNotFoundException("Category Not Found with id - "+ id));
        return CategoryMapper.mapToCategoryDto(getCategory);
    }

    @Override
    public List<CategoryDto> getAllCategories() {

        List<Category> allCategories = categoryRepository.findAll();
        log.info("All Categories Found : {} ",  allCategories);
        List<CategoryDto> categoryDtos = allCategories.stream()
                .map((category -> CategoryMapper.mapToCategoryDto(category)))
                .toList();
        return categoryDtos;
    }

    @Override
    public CategoryDto updateCategory(Long id, CategoryDto categoryDto) {

        Category updateCategory = categoryRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Category Not Found with id - "+ id));
        // set name
        updateCategory.setName(categoryDto.name());
        // save
        Category savedCategory = categoryRepository.save(updateCategory);
        return CategoryMapper.mapToCategoryDto(savedCategory);
    }

    @Override
    public void deleteCategory(Long id) {

        // delete category
        Category deleteCategory = categoryRepository.findById(id)
                .orElseThrow(()-> new ResourceNotFoundException("Category Not Found with id - "+ id));
        // delete category
        categoryRepository.delete(deleteCategory);
    }
}
