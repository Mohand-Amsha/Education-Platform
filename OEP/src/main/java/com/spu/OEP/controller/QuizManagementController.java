package com.spu.OEP.controller;

import com.spu.OEP.DTO.AddQuestionDTO;
import com.spu.OEP.DTO.CreateQuizDTO;
import com.spu.OEP.DTO.EditQuestionDTO;
import com.spu.OEP.service.QuizManagementService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/quiz")
public class QuizManagementController {
    @Autowired
    private QuizManagementService quizManagementService;
    @PostMapping("/create")
    public ResponseEntity<?>createQuizController(@RequestBody CreateQuizDTO createQuizDTO){
        return ResponseEntity.ok(quizManagementService.createQuizService(createQuizDTO));
    }
    @DeleteMapping("/{quizId}")
    public ResponseEntity<?>deleteQuizController(@PathVariable("quizId")long quizId){
        return ResponseEntity.ok(quizManagementService.deleteQuizService(quizId));
    }
    @GetMapping("/{chapterId}/get")
    public ResponseEntity<?>getQuizController(@PathVariable("chapterId")long chapterId){
        return ResponseEntity.ok(quizManagementService.getQuizService(chapterId));
    }
    @DeleteMapping("/{questionId}/{quizId}/question")
    public ResponseEntity<?>deleteQuestionController(@PathVariable("quizId")long quizId,@PathVariable("questionId")long questionId ){
        return ResponseEntity.ok(quizManagementService.deleteQuestionService(questionId,quizId));
    }
    @DeleteMapping("/question")
    public ResponseEntity<?>addQuestionController(@RequestBody AddQuestionDTO addQuestionDTO){
        return ResponseEntity.ok(quizManagementService.addQuestionService(addQuestionDTO));
    }
    @PostMapping("/edit/question")
    public ResponseEntity<?>editQuestionController(@RequestBody EditQuestionDTO editQuestionDTO){
        return ResponseEntity.ok(quizManagementService.editQuestionService(editQuestionDTO));
    }
    @PostMapping("/edit/{quizId}/{title}")
    public ResponseEntity<?>editQuestionController(@PathVariable("quizId")long quizId,@PathVariable("title")String title){
        return ResponseEntity.ok(quizManagementService.editQuizService(quizId,title));
    }




}
