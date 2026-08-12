package org.example.eleraninga001m1;

import org.example.eleraninga001m1.feature.course.Course;
import org.example.eleraninga001m1.feature.course.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

import java.util.List;

@SpringBootApplication
@EnableJpaAuditing
@EnableConfigurationProperties
public class ELeraningA001M1Application implements CommandLineRunner {
    public static void main(String[] args) {
        SpringApplication.run(ELeraningA001M1Application.class, args);
    }
    private CourseRepository courseRepository;

    @Autowired
    public void setCourseRepository(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Override
    public void run(String... args) {

        List<Course> allCourses = courseRepository.allCourses();

        allCourses.forEach(System.out::println);

        Course course =
                courseRepository.byId(1);

        System.out.println(course);
    }
}
