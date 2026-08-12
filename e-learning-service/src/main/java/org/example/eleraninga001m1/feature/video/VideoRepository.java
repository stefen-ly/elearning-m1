package org.example.eleraninga001m1.feature.video;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface VideoRepository extends JpaRepository<Video, Integer> {

    Page<Video> findAllByIsDeletedFalse(Pageable pageable);

    Optional<Video> findBySlugAndIsDeletedFalse(String slug);
}
