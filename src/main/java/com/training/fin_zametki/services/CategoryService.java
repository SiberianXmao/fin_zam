package com.training.fin_zametki.services;

import com.training.fin_zametki.exceptionHandler.ResourceNotFoundException;
import com.training.fin_zametki.mapper.CategoryMapper;
import com.training.fin_zametki.models.Category;
import com.training.fin_zametki.models.User;
import com.training.fin_zametki.models.dto.category.CategoryRequest;
import com.training.fin_zametki.models.dto.category.CategoryResponse;
import com.training.fin_zametki.repositories.CategoryRepository;
import com.training.fin_zametki.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;
    private final CategoryMapper categoryMapper;

    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    public List<CategoryResponse> getAllCategoriesByUserId(Long userId) {
        User user = getUserOrThrow(userId);
        return categoryRepository.findAllByUser(user)
                .stream()
                .map(categoryMapper::toResponse)
                .collect(Collectors.toList());
    }

    public CategoryResponse getCategoryById(Long userId, Long categoryId) {
        User user = getUserOrThrow(userId);
        Category category = categoryRepository.findByIdAndUser(categoryId,user)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
        return categoryMapper.toResponse(category);
    }

    @Transactional
    public CategoryResponse createCategory(Long userId, CategoryRequest categoryRequest) {
        User user = getUserOrThrow(userId);
        Category category = categoryMapper.toEntity(categoryRequest);
        category.setUser(user);
        category.setCreatedAt(LocalDateTime.now());
        Category savedCategory = categoryRepository.save(category);
        return categoryMapper.toResponse(savedCategory);
    }


    @Transactional
    public CategoryResponse updateCategory(Long userId, Long categoryId, CategoryRequest categoryRequest) {
        User user = getUserOrThrow(userId);
        Category category = categoryRepository.findByIdAndUser(categoryId,user)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
        category.setName(categoryRequest.getName());
        category.setType(categoryRequest.getType());

        Category savedCategory = categoryRepository.save(category);
        return categoryMapper.toResponse(savedCategory);
    }

    @Transactional
    public void deleteCategory(Long userId, Long categoryId) {
        User user = getUserOrThrow(userId);
        Category category = categoryRepository.findByIdAndUser(categoryId,user)
                .orElseThrow(() -> new ResourceNotFoundException("Category not found"));
        categoryRepository.delete(category);
    }

    // --- вспомогательный метод для проверки пользователей---
    private User getUserOrThrow(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User with id=" + userId + " not found"));
    }

}
