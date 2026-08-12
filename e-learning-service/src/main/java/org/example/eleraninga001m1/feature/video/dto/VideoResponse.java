package org.example.eleraninga001m1.feature.video.dto;

public record VideoResponse(
        Integer id,
        String slug,
        String title,
        String duration,
        String youtubeId,
        Boolean isPublic,
        String courseSlug
) {
}
