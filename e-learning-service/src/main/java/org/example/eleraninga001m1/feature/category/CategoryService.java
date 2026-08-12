package org.example.eleraninga001m1.feature.category;

import org.example.eleraninga001m1.feature.category.dto.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface CategoryService {
    CategoryResponse createCategories(CategoryRequest request);
    List<CategoryResponse> getAllCategories();
    CategoryResponse getCategoryById(Integer id);
    CategoryResponse updateCategoryById(Integer id, CategoryUpdateRequest request);
    void deleteCategoryById(Integer id);
    Page<CategoryResponse> getAll(Pageable pageable);
}