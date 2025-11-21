package com.tracker.expense_tracker_app.controller;

import com.tracker.expense_tracker_app.dto.CategoryDto;
import com.tracker.expense_tracker_app.entity.Category;
import com.tracker.expense_tracker_app.service.CatergoryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(
        name = "CRUD  REST APIs for Category Resource",
        description = "CRUD  REST APIs for Category Resource - Create, Update, Get and Delete"
)
@AllArgsConstructor
@RestController
@RequestMapping("/api/categories")
public class CategoryController {

    private CatergoryService catergoryService;

    @Operation(
            summary = "Create Category Rest Api",
            description = "Create Category Rest API to save in database"
    )
    @ApiResponse(
            responseCode = "201",
            description = "HTTP status 201 CREATED"
    )
    @PostMapping("/save")
    public ResponseEntity<CategoryDto> saveCategory(@RequestBody CategoryDto categoryDto) {

        CategoryDto saveCategory = catergoryService.createCategory(categoryDto);
        return new ResponseEntity<>(saveCategory, HttpStatus.CREATED);
    }

    @Operation(
            summary = "Get Category Rest Api",
            description = "Get Category Rest API to fetch from database"
    )
    @ApiResponse(
            responseCode = "200",
            description = "HTTP status 200 OK"
    )
    @GetMapping("/{id}")
    public ResponseEntity<CategoryDto> getCategory(@PathVariable("id") Long id) {

        CategoryDto categoryDto = catergoryService.getCategoryDetails(id);
        return new ResponseEntity<>(categoryDto, HttpStatus.OK);
    }

    @Operation(
            summary = "Get All Categories",
            description = "Retrieve all categories from the database"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Categories retrieved successfully"
    )
    @GetMapping("/all")
    public ResponseEntity<List<CategoryDto>> getAllCategories() {

        List<CategoryDto> allCategories = catergoryService.getAllCategories();
        return new ResponseEntity<>(allCategories, HttpStatus.OK);
    }

    @Operation(
            summary = "Update Category",
            description = "Update an existing category in the database"
    )
    @ApiResponse(
                    responseCode = "200",
                    description = "Category updated successfully"
    )
    @PutMapping("/update/{id}")
    public ResponseEntity<CategoryDto> updateCategory(@PathVariable("id") Long id,
                                                      @RequestBody CategoryDto categoryDto) {

        CategoryDto updateCategory = catergoryService.updateCategory(id, categoryDto);
        return new ResponseEntity<>(updateCategory, HttpStatus.OK);
    }

    @Operation(
            summary = "Delete Category",
            description = "Delete a category from the database"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Category deleted successfully"
    )
    @DeleteMapping("delete/{id}")
    public ResponseEntity<String> deleteCategory(@PathVariable("id") Long id) {
        catergoryService.deleteCategory(id);
        return new ResponseEntity<>("Category Deleted Successfully", HttpStatus.OK);
    }
}
