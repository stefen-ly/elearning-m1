package org.example.eleraninga001m1.feature.video;

import org.example.eleraninga001m1.feature.video.dto.VideoResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface VideoService {

    Page<VideoResponse> getAllVideos(Pageable pageable);

    VideoResponse getVideoBySlug(String slug);
}
