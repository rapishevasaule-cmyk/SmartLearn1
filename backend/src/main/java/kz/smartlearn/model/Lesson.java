package kz.smartlearn.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "lessons")
@Getter @Setter @Builder @NoArgsConstructor @AllArgsConstructor
public class Lesson {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    private Course course;
    private String title;
    @Column(columnDefinition = "TEXT")
    private String content;
    private int position;
}
