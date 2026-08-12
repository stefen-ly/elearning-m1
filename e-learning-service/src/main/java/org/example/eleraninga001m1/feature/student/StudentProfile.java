package org.example.eleraninga001m1.feature.student;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.eleraninga001m1.feature.enrollement.Enrollment;

import java.util.List;

@Getter
@Setter
@Entity
@NoArgsConstructor
@Table(name = "student_profiles")
public class StudentProfile {

    @Id
    private String userId;
    private String profilePicture;
    private String university;
    private String major;
    private String phoneNumber;
    private String gitHubLink;
    private String facebookLink;

    @OneToMany(mappedBy = "student")
    private List<Enrollment> enrollments;
}