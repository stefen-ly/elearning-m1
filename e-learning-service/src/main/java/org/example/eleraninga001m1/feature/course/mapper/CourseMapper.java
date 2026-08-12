package org.example.eleraninga001m1.feature.course.mapper;
import org.example.eleraninga001m1.feature.course.Course;
import org.example.eleraninga001m1.feature.course.dto.CourseResponse;
import org.example.eleraninga001m1.feature.course.dto.CreateCourseRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CourseMapper {
    Course mapCreateCourseRequestToCourse(CreateCourseRequest createCourseRequest);
    CourseResponse mapCourseToCourseResponse(Course course);
}
