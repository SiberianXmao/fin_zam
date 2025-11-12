package com.training.fin_zametki.controllers;

import com.training.fin_zametki.models.Category;
import com.training.fin_zametki.models.dto.category.CategoryDTO;
import com.training.fin_zametki.models.dto.category.CategoryRequest;
import com.training.fin_zametki.models.dto.category.CategoryResponse;
import com.training.fin_zametki.services.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/users/{userId}/categories")
@Valid
public class CategoryController {

    private final CategoryService categoryService;

    @GetMapping
    public ResponseEntity<List<CategoryResponse>> getCategories(
            @PathVariable("userId") Long userId
    ) {
        List<CategoryResponse> categories = categoryService.getAllCategoriesByUserId(userId);
        return  ResponseEntity.ok(categories);
    }

    @GetMapping("/{categoryId}")
    public ResponseEntity<CategoryResponse> getCategoryById(
            @PathVariable("userId") Long userId,
            @PathVariable("categoryId") Long categoryId
    ) {
        CategoryResponse categoryResponse = categoryService.getCategoryById(userId, categoryId);
        return ResponseEntity.ok(categoryResponse);
    }

    @PostMapping
    public ResponseEntity<CategoryResponse> createCategory(
            @PathVariable("userId") Long userId,
            @Valid @RequestBody CategoryRequest request
    ) {
        CategoryResponse categoryResponse = categoryService.createCategory(userId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(categoryResponse);
    }

    @PutMapping("/{categoryId}")
    public ResponseEntity<CategoryResponse> updateCategory(
            @PathVariable("userId") Long userId,
            @PathVariable("categoryId") Long categoryId,
            @Valid @RequestBody CategoryRequest request
    ) {
        CategoryResponse categoryResponse = categoryService.updateCategory(userId, categoryId, request);
        return ResponseEntity.ok(categoryResponse);
    }

    @DeleteMapping("/{categoryId}")
    public ResponseEntity<Void> deleteCategory(
            @PathVariable("userId") Long userId,
            @PathVariable("categoryId") Long categoryId) {
        categoryService.deleteCategory(userId, categoryId);
        return ResponseEntity.noContent().build();
    }



}
