package com.spu.OEP.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class LiveSchedule {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long liveScheduleId;
    @Column(nullable = false)
    private String title;
    @Column(nullable = false)
    private LocalDateTime duration;
    @Column(nullable = false)
    private LocalDateTime beganDate;
    @Column(nullable = false)
    private LocalDateTime endDate;
    private List<String>agenda;
    @ManyToOne
    Instructor instructor;
}
