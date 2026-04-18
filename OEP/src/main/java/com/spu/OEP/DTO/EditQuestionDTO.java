package com.spu.OEP.DTO;

import com.spu.OEP.model.Question;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class EditQuestionDTO {
    private long quizId;
    private long questionId;
    private Question question;
}
