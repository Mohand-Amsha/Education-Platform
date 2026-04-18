package com.spu.OEP.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Collection;
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long courseId;
    @Column(nullable = false)
    private String title;
    @Column(nullable = false)
    private String description;
    private String coverUrl;
    private String coverPublicId;
    private BigDecimal price;//chang create.. update..edit course
    @Enumerated(EnumType.STRING)
    @Column
    private CourseLevels courseLevel;
    private final LocalDateTime publishDate=LocalDateTime.now();
    @ManyToOne
    private Instructor instructor;
    @ManyToOne
    private CourseCategories courseCategories;
    @OneToMany(mappedBy = "reqId",cascade = CascadeType.ALL,fetch = FetchType.EAGER)
    private Collection<CourseRequirements> courseRequirements;
    @OneToMany(mappedBy = "toolId",cascade = CascadeType.ALL,fetch = FetchType.EAGER)
    private Collection<CourseTools> courseTools;
    @ManyToOne
    private CoursePlayList coursePlayList;
    @OneToMany(mappedBy = "commentId",cascade = CascadeType.ALL)
    private Collection<Comment>comments;
    @OneToMany(mappedBy = "chapterId",cascade = CascadeType.ALL)
    private Collection<CourseChapter> courseChapters;
    @OneToMany(mappedBy = "course",cascade = CascadeType.ALL)
    private Collection<BookmarkCourse> bookmarkCourse;
    @OneToMany(mappedBy = "course",cascade = CascadeType.ALL)
    private Collection<Enrollment> enrollments;


}
