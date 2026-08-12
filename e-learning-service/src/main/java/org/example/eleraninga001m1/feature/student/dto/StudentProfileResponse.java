package org.example.eleraninga001m1.feature.student.dto;

import lombok.Builder;

@Builder
public record StudentProfileResponse(
        String userId,
        String email,
        String firstName,
        String lastName,
        String gender,
        String biography,
        String university,
        String major,
        String phoneNumber,
        String gitHubLink,
        String facebookLink,
        String profilePicture
) {
}
