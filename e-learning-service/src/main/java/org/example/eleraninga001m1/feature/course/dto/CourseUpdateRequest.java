package org.example.eleraninga001m1.feature.course.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record CourseUpdateRequest(

        @Size(max = 255)
        String slug,

        @Size(max = 255)
        String keyword,

        @Size(max = 255)
        String title,

        String description,

        @Size(max = 255)
        String thumbnail,

        @Positive
        @Max(50)
        Float totalHours,

        @Size(max = 50)
        String level,

        @Positive
        BigDecimal price,

        @Positive
        Float discountPercent,

        Integer categoryId,

        String instructorId,

        Boolean isPublished
) {
}