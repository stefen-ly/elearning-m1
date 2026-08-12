package org.example.eleraninga001m1.feature.category.mapper;

import org.example.eleraninga001m1.feature.category.Category;
import org.example.eleraninga001m1.feature.category.dto.CategoryRequest;
import org.example.eleraninga001m1.feature.category.dto.CategoryResponse;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    CategoryResponse categoryToResponse(Category category);

    Category categoryToEntity(CategoryRequest request);
}