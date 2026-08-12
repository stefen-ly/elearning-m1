package org.example.eleraninga001m1.feature.course;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.eleraninga001m1.feature.course.dto.CourseResponse;
import org.example.eleraninga001m1.feature.course.dto.CourseUpdateRequest;
import org.example.eleraninga001m1.feature.course.dto.CreateCourseRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/courses")
@RequiredArgsConstructor
public class CourseController {

    private final CourseService courseService;


    // For basic config jwt
    @ResponseStatus(HttpStatus.CREATED)
    @PostMapping
    public CourseResponse createCourse(
            @Valid @RequestBody CreateCourseRequest createCourseRequest
    ) {
        return courseService.createCourse(createCourseRequest);
    }

    @GetMapping
    public Page<CourseResponse> getAllCourses(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());

        return courseService.getAllCourses(pageable);
    }

    @GetMapping("/{slug}")
    public CourseResponse getCourseBySlug(
            @PathVariable String slug
    ) {
        return courseService.getCourseBySlug(slug);
    }

    @PutMapping("/{id}")
    public CourseResponse updateCourse(
            @PathVariable Integer id,
            @Valid @RequestBody CourseUpdateRequest request
    ) {
        return courseService.updateCourse(id, request);
    }

    @ResponseStatus(HttpStatus.NO_CONTENT)
    @DeleteMapping("/{id}")
    public void deleteCourse(
            @PathVariable Integer id
    ) {
        courseService.deleteCourse(id);
    }
}