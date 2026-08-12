package org.example.eleraninga001m1.feature.video.mapper;

import org.example.eleraninga001m1.feature.video.Video;
import org.example.eleraninga001m1.feature.video.dto.VideoResponse;
import org.springframework.stereotype.Component;

@Component
public class VideoMapper {

    public VideoResponse toResponse(Video video) {
        String courseSlug = video.getCourse() == null ? null : video.getCourse().getSlug();

        return new VideoResponse(
                video.getId(),
                video.getSlug(),
                video.getTitle(),
                video.getDuration(),
                video.getYoutubeId(),
                video.getIsPublic(),
                courseSlug
        );
    }
}
