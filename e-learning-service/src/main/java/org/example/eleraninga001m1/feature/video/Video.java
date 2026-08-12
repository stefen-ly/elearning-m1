package org.example.eleraninga001m1.feature.video;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.eleraninga001m1.feature.comment.Comment;
import org.example.eleraninga001m1.feature.course.Course;

import java.util.List;

@Getter
@Setter
@Entity
@NoArgsConstructor
@Table(name = "videos")
public class Video {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String slug;
    private String title;
    private String duration;

    private  String youtubeId;

    private Boolean isPublic;
    private Boolean isDeleted;

    @ManyToOne
    private Course course;

    @OneToMany(mappedBy = "video")
    private List<Comment> comments;
}
