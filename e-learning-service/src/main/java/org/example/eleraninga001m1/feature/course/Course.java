package org.example.eleraninga001m1.feature.course;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.eleraninga001m1.config.auditing.BaseEntity;
import org.example.eleraninga001m1.feature.category.Category;
import org.example.eleraninga001m1.feature.enrollement.Enrollment;
import org.example.eleraninga001m1.feature.instructor.InstructorProfile;
import org.example.eleraninga001m1.feature.video.Video;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@Entity
@NoArgsConstructor
@Table(name = "courses")
public class Course extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String slug;
    private String keyword;
    private String title;
    private String description;
    private String thumbnail;
    private Float starRating;
    private Integer countRating;
    private Float totalHours;
    private String level;
    private BigDecimal price;
    private Float discountPercent;

    private Boolean isPublished;
    private Boolean isDeleted;
    @ManyToOne
    private Category category;

    @OneToMany(mappedBy = "course")
    private List<Video> videos;

    @OneToMany(mappedBy = "course")
    private List<Enrollment> enrollments;

    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "instructor_id")
    private InstructorProfile instructorProfile;

}
