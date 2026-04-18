package com.spu.OEP.DTO;

import com.spu.OEP.model.Question;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class CreateQuizDTO {
    private long chapterId;
    private String quizTitle;
    ArrayList<Question> questions;
}
