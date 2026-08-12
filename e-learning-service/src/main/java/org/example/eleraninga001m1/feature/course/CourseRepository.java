package org.example.eleraninga001m1.feature.course;
import org.example.eleraninga001m1.feature.course.dto.CourseResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;


public interface CourseRepository extends JpaRepository<Course, Integer> {
    boolean existsBySlug(String slug);
    boolean existsBySlugAndIdNot(String slug, Integer id);
    Optional<Course> findBySlug(String slug);
    List<Course> allCourses();
    Course byId(Integer id);
    Page<Course> findAllByIsDeletedFalse(Pageable pageable);
}