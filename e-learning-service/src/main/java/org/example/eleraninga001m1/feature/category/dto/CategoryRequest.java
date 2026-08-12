package org.example.eleraninga001m1.feature.category.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CategoryRequest(
        @NotBlank(message = "Category name is required")
        @Size(min = 2, max = 100, message = "Category name must be between 2 to 100 characters")
        String name,

        @NotBlank(message = "Category icon is required")
        String icon
) {}