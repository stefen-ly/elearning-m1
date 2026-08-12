package org.example.eleraninga001m1.feature.video;

import lombok.RequiredArgsConstructor;
import org.example.eleraninga001m1.feature.video.dto.VideoResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/videos")
@RequiredArgsConstructor
public class VideoController {

    private final VideoService service;

    @GetMapping
    public Page<VideoResponse> getAllVideos(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        return service.getAllVideos(pageable);
    }

    @GetMapping("/{slug}")
    public VideoResponse getVideoBySlug(@PathVariable String slug) {
        return service.getVideoBySlug(slug);
    }
}
