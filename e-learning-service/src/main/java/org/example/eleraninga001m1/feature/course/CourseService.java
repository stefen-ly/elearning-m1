package org.example.eleraninga001m1.feature.course;

import org.example.eleraninga001m1.feature.course.dto.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CourseService {
    CourseResponse createCourse(CreateCourseRequest createCourseRequest);
    Page<CourseResponse> getAllCourses(Pageable pageable);
    CourseResponse getCourseBySlug(String slug);
    CourseResponse updateCourse(Integer id, CourseUpdateRequest request);
    void deleteCourse(Integer id);
}