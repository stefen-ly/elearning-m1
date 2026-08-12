package org.example.eleraninga001m1.feature.category.dto;

import jakarta.validation.constraints.Size;

public record CategoryUpdateRequest(
        @Size(min = 2, max = 100, message = "Category name must be between 2 to 100 character")
        String name,

        String icon
) {}