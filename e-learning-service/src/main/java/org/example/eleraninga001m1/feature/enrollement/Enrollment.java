package org.example.eleraninga001m1.feature.enrollement;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.eleraninga001m1.feature.course.Course;
import org.example.eleraninga001m1.feature.student.StudentProfile;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@NoArgsConstructor
@Table(name = "enrollments")
public class Enrollment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Boolean paymentStatus;
    private String paymentMethod;
    private LocalDate paymentAt;
    private LocalDate enrolledAt;

    @ManyToOne
    @JoinColumn(name = "student_id")
    private StudentProfile student;

    @ManyToOne
    @JoinColumn(name = "course_id")
    private Course course;
}