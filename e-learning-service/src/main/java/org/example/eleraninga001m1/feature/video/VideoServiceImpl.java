package org.example.eleraninga001m1.feature.video;

import lombok.RequiredArgsConstructor;
import org.example.eleraninga001m1.exception.NotFoundException;
import org.example.eleraninga001m1.feature.video.dto.VideoResponse;
import org.example.eleraninga001m1.feature.video.mapper.VideoMapper;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class VideoServiceImpl implements VideoService {

    private final VideoRepository repository;
    private final VideoMapper mapper;

    @Override
    public Page<VideoResponse> getAllVideos(Pageable pageable) {
        return repository.findAllByIsDeletedFalse(pageable)
                .map(mapper::toResponse);
    }

    @Override
    public VideoResponse getVideoBySlug(String slug) {
        Video video = repository.findBySlugAndIsDeletedFalse(slug)
                .orElseThrow(() -> new NotFoundException("Video not found"));

        return mapper.toResponse(video);
    }
}
