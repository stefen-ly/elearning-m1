package org.example.eleraninga001m1.feature.category;

import lombok.RequiredArgsConstructor;
import org.example.eleraninga001m1.exception.DuplicateResourceException;
import org.example.eleraninga001m1.exception.NotFoundException;
import org.example.eleraninga001m1.feature.category.dto.*;
import org.example.eleraninga001m1.feature.category.mapper.CategoryMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository repository;
    private final CategoryMapper mapper;

    @Override
    @Transactional
    public CategoryResponse createCategories(CategoryRequest request) {
        if (repository.existsByName(request.name())) {
            throw new DuplicateResourceException("Category already exist");
        }

        Category category = mapper.categoryToEntity(request);
        repository.save(category);

        return mapper.categoryToResponse(category);
    }

    @Override
    public List<CategoryResponse> getAllCategories() {
        return repository.findAllByIsDeletedFalse()
                .stream()
                .map(mapper::categoryToResponse)
                .toList();
    }

    @Override
    public CategoryResponse getCategoryById(Integer id) {
        Category category = repository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new NotFoundException("Category not found"));

        return mapper.categoryToResponse(category);
    }

    @Override
    @Transactional
    public CategoryResponse updateCategoryById(Integer id, CategoryUpdateRequest request) {
        Category category = repository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new NotFoundException("Category not found or cannot be updated"));

        if (request.name() != null && !request.name().isBlank()) {
            if (repository.existsByNameAndIdNot(request.name(), id)) {
                throw new DuplicateResourceException("Category name already taken by another resource");
            }
            category.setName(request.name());
        }

        if (request.icon() != null && !request.icon().isBlank()) {
            category.setIcon(request.icon());
        }

        repository.save(category);
        return mapper.categoryToResponse(category);
    }

    @Override
    @Transactional
    public void deleteCategoryById(Integer id) {
        Category category = repository.findByIdAndIsDeletedFalse(id)
                .orElseThrow(() -> new NotFoundException("Category not found"));

        category.setIsDeleted(true);
        repository.save(category);
    }

    @Override
    public Page<CategoryResponse> getAll(Pageable pageable) {
        return repository.findAllByIsDeletedFalse(pageable)
                .map(mapper::categoryToResponse);
    }
}