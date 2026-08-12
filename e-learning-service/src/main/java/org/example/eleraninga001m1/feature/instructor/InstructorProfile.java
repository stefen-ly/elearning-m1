package org.example.eleraninga001m1.feature.instructor;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.eleraninga001m1.config.auditing.BaseEntity;
import org.example.eleraninga001m1.feature.course.Course;

import java.util.List;

@Getter
@Setter
@Entity
@NoArgsConstructor
@Table(name = "instructor_profiles")
public class InstructorProfile extends BaseEntity {

    public InstructorProfile(String userId) {
        this.userId = userId;
    }

    @Id
    private String userId;

    private String biography;
    private String jobTitle;
    private String phoneNumber;
    private String githubLink;
    private String facebookLink;

    @OneToMany(mappedBy = "instructorProfile")
    private List<Course> courses;
}
