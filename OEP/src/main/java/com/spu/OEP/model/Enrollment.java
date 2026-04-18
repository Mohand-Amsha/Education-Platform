package com.spu.OEP.model;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
@Entity
@Data
@Builder
public class Enrollment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long enrollmentId;
    private final LocalDateTime enrollmentDate=LocalDateTime.now();
    @ManyToOne
    private User student;
    @ManyToOne
    private Course course;
    @OneToOne
    private Transaction transaction;
}
