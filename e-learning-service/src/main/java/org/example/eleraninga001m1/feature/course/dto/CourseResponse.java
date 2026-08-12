package org.example.eleraninga001m1.feature.course.dto;

import org.example.eleraninga001m1.feature.category.dto.CategoryResponse;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record CourseResponse(
        String slug,
        String keyword,
        String title,
        String description,
        String thumbnail,
        Float starRating,
        Integer countRating,
        Float totalHours,
        String level,
        BigDecimal price,
        Float discountPercent,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        CategoryResponse category,
        String instructorName,
        Boolean isPublished
) {
}
