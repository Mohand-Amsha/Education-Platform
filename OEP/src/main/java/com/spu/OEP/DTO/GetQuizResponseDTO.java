package com.spu.OEP.DTO;

import com.spu.OEP.model.Question;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Collection;
@Data
@Builder
public class GetQuizResponseDTO {
    private long quizId;
    private String quizTitle;
    private Collection<QuestionDTO>questionDTOS;
    private String message;
}
