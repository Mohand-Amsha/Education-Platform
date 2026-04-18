package com.spu.OEP.DTO;

import com.spu.OEP.model.Question;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AddQuestionDTO {
    private long quizId;
    private Question question;

}
