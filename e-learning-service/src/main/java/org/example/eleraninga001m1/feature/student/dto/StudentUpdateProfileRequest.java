package org.example.eleraninga001m1.feature.student.dto;

import org.example.eleraninga001m1.feature.auth.dto.GenderOption;

public record StudentUpdateProfileRequest(
        String firstName,
        String lastName,
        GenderOption gender,
        String biography,

        String profilePicture,
        String university,
        String major,
        String phoneNumber,
        String githubLink,
        String facebookLink
) {
}
