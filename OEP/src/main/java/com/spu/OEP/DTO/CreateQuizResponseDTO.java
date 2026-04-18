package com.spu.OEP.DTO;

import com.spu.OEP.model.Question;
import lombok.*;

import java.util.ArrayList;
import java.util.Collection;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
public class CreateQuizResponseDTO {
    private long chapterId;
    private long quizId;
    private String quizTitle;
    private Collection<QuestionDTO>questionDTOS;
    private String message;
}
