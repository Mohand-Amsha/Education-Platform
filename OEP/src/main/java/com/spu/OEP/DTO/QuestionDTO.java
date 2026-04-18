package com.spu.OEP.DTO;

import jakarta.persistence.Column;
import lombok.Builder;
import lombok.Data;

import java.util.List;
@Data
@Builder
public class QuestionDTO {
    private long questionId;
    private String question;
    private List<String> options;
    private String correctAnswer;
    private double point;
}
