package com.spu.OEP.model;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
@Entity
@Data
@Builder
public class Followers {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long followId;
    private final LocalDateTime followDate=LocalDateTime.now();
    @ManyToOne
    private User student;
    @ManyToOne
    private Instructor instructor;
}
