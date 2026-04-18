package com.spu.OEP.DTO;

import lombok.Builder;
import lombok.Data;

import java.util.Collection;
@Builder
@Data

public class DeleteQuestionDTO {
    private long quizId;
    private Collection<QuestionDTO>questionDTOS;
    private String message;
}
