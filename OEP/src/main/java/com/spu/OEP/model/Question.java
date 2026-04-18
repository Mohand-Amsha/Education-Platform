package com.spu.OEP.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.Cascade;

import java.util.List;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Builder
public class Question {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long questionId;
    @Column(nullable = false)
    private String question;
    private List<String>options;
    @Column(nullable = false)
    private String correctAnswer;
    private double point;
    @ManyToOne
    @JoinColumn(name = "quiz_quiz_id")
    private Quiz quiz;
}
