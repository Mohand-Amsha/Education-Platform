package com.spu.OEP.service;

import com.spu.OEP.DTO.AddQuestionDTO;
import com.spu.OEP.DTO.CreateQuizDTO;
import com.spu.OEP.DTO.EditQuestionDTO;
import com.spu.OEP.model.Question;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
@SpringBootTest
class QuizManagementServiceTest {
    @Autowired
    private QuizManagementService quizManagementService;
    @Test
    void testTheSuccessOfCreateQuiz(){
        ArrayList<Question>questions=new ArrayList<>();
        questions.add(Question.builder().question("how").options(List.of("eat","drink","fuck")).correctAnswer("fuck").point(5).build());
        questions.add(Question.builder().question("why").options(List.of("eat","drink","fuck")).correctAnswer("fuck").point(5).build());
        questions.add(Question.builder().question("what to").options(List.of("eat","drink","fuck")).correctAnswer("fuck").point(5).build());
        assertEquals("success",quizManagementService.createQuizService(CreateQuizDTO.builder()
                .quizTitle("First Chapter Quiz").chapterId(1).questions(questions).build()).getMessage());
    }
    @Test
    void testTheSuccessOfDeleteQuiz(){
        assertEquals("success",quizManagementService.deleteQuizService(1));
  }
      @Test
      void testTheSuccessOfGetQuiz(){
            assertEquals("success",quizManagementService.getQuizService(1).getMessage());
      }
      @Test
      void testTheSuccessOfDeleteQuestion(){
        assertEquals("success",quizManagementService.deleteQuestionService(53,2 ).getMessage());
      }
      @Test
      void testTheSuccessOfAddQuestion(){
        assertEquals("success",quizManagementService.addQuestionService(AddQuestionDTO.builder()
                .quizId(2)
                .question(Question.builder().question("The mein benefit of low is?")
                .options(List.of("to save humans life","to have more money","to have fun"))
                .correctAnswer("to have more money")
                .point(5)
                .build()).build()).getMessage());
      }
      @Test
      void testTheSuccessOfEditQuestion(){
        assertEquals("success",quizManagementService.editQuestionService(EditQuestionDTO.builder()
                        .questionId(102).quizId(2) .question(Question.builder().question("The main benefit of low is?")
                        .options(List.of("to save humans life","to have more money","to have fun"))
                        .correctAnswer("to have more money")
                        .point(5)
                        .build())
                .build()).getMessage());
      }
      @Test
      void testTheSuccessOfEditQuiz(){
        assertEquals("success",quizManagementService.editQuizService(2,"Not the first one").getMessage());
      }

}