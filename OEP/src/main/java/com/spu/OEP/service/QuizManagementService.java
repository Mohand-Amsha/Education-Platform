package com.spu.OEP.service;

import com.spu.OEP.DTO.*;
import com.spu.OEP.model.CourseChapter;
import com.spu.OEP.model.Question;
import com.spu.OEP.model.Quiz;
import com.spu.OEP.repository.CourseChapterRepo;
import com.spu.OEP.repository.QuestionRepo;
import com.spu.OEP.repository.QuizRepo;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

@Service
public class QuizManagementService {
    @Autowired
    private CourseChapterRepo courseChapterRepo;
    @Autowired
    private QuizRepo quizRepo;
    @Autowired
    private QuestionRepo questionRepo;
    public CreateQuizResponseDTO createQuizService(CreateQuizDTO createQuizDTO) {
        //todo modify the CreateQuizDTO the questions part;
        CourseChapter courseChapter= courseChapterRepo.findById(createQuizDTO.getChapterId()).orElse(null);
        if (courseChapter==null){
            return CreateQuizResponseDTO.builder().message("chapter not found").build();
        }
        if (createQuizDTO.getQuizTitle()!=null){
            for (Question q: createQuizDTO.getQuestions()) {
                if (q.getQuestion()==null||q.getCorrectAnswer()==null){
                    return CreateQuizResponseDTO.builder().message("invalid question").build();
                }
                for (String option:q.getOptions()) {
                    if (option==null){
                        return CreateQuizResponseDTO.builder().message("invalid option").build();
                    }
                }
                if (!q.getOptions().contains(q.getCorrectAnswer())){
                    return CreateQuizResponseDTO.builder().message("invalid correct answer").build();

                }
                if (q.getPoint()<=0){
                    return CreateQuizResponseDTO.builder().message("question points most be more then zero").build();
                }
            }
        }
        if (createQuizDTO.getQuestions().size() >20){
            return CreateQuizResponseDTO.builder().message("the quiz should contain less 21 questions").build();
        }
        try {
            Quiz quiz= quizRepo.save(Quiz.builder().title(createQuizDTO.getQuizTitle()).build());
            createQuizDTO.getQuestions().forEach(question -> question.setQuiz(quiz));
            List<Question> questions=questionRepo.saveAll(createQuizDTO.getQuestions());
            courseChapterRepo.updateQuizById(createQuizDTO.getChapterId(),quiz.getQuizId());
            List<QuestionDTO> questionDTOS= questions.stream()
                    .map(question ->QuestionDTO.builder().questionId(question.getQuestionId())
                            .question(question.getQuestion())
                            .options(question.getOptions())
                            .correctAnswer(question.getCorrectAnswer())
                            .point(question.getPoint())
                            .build()).toList();
            return CreateQuizResponseDTO.builder()
                    .chapterId(createQuizDTO.getChapterId())
                    .quizId(quiz.getQuizId())
                    .quizTitle(quiz.getTitle())
                    .questionDTOS(questionDTOS)
                    .message("success")
                    .build();

        }catch (Exception e){
           throw new RuntimeException(e.getMessage());
        }

    }
    @Transactional
    public String deleteQuizService(long quizId) {
        try {
            Quiz quiz = quizRepo.findById(quizId)
                    .orElseThrow(() -> new EntityNotFoundException("Quiz not found"));

            CourseChapter courseChapter= courseChapterRepo.findByQuizQuizId(quizId);
            if (courseChapter!=null){
                courseChapter.setQuiz(null);
                courseChapterRepo.save(courseChapter);
            }
            quiz.getQuestions().clear();
            quizRepo.saveAndFlush(quiz);
            quizRepo.delete(quiz);
            return "success";
        } catch (Exception e) {
            return "Failed: " + e.getMessage();
        }
    }

    public GetQuizResponseDTO getQuizService(long chapterId) {
        CourseChapter courseChapter=courseChapterRepo.findById(chapterId).orElse(null);
        if (courseChapter!=null){
            Quiz quiz=courseChapter.getQuiz();
            return GetQuizResponseDTO.builder().quizTitle(quiz.getTitle()).quizId(quiz.getQuizId()).questionDTOS(quiz.getQuestions().stream().map(question -> QuestionDTO.builder()
                    .questionId(question.getQuestionId())
                    .question(question.getQuestion())
                    .options(question.getOptions())
                    .correctAnswer(question.getCorrectAnswer())
                    .point(question.getPoint())

                    .build()).toList()).message("success").build();
        }
        return GetQuizResponseDTO.builder().message("fail").build();

    }

    public DeleteQuestionDTO deleteQuestionService(long questionId,long quizId) {
        Quiz quiz= quizRepo.findById(quizId).orElse(null);
        if (quiz==null){
            return DeleteQuestionDTO.builder().message("invalid quiz").build();
        }
        if (!questionRepo.existsById(questionId)){
            return DeleteQuestionDTO.builder().message("invalid  question").build();
        }
        Collection<Question> q= quiz.getQuestions().stream().filter(question -> question.getQuestionId()!=questionId).toList();
        quiz.setQuestions(q);
        quizRepo.save(quiz);
        return quizRepo.findById(quizId).map(quiz1 ->
                DeleteQuestionDTO.builder()
                        .message("success")
                        .quizId(quiz1.getQuizId())
                        .questionDTOS(quiz1.getQuestions().stream().map(question -> QuestionDTO.builder()
                                .questionId(question.getQuestionId())
                                .question(question.getQuestion())
                                .options(question.getOptions())
                                .correctAnswer(question.getCorrectAnswer())
                                .point(question.getPoint())
                                .build()).toList())
                        .build()).orElse(DeleteQuestionDTO.builder().message("fail").build());
    }

    public GetQuizResponseDTO addQuestionService(AddQuestionDTO addQuestionDTO) {
        Quiz quiz= quizRepo.findById(addQuestionDTO.getQuizId()).orElse(null);
        if (quiz==null){
            return GetQuizResponseDTO.builder().message("invalid quiz").build();
        }
        if (quiz.getQuestions().size()>20){
            return GetQuizResponseDTO.builder().message("can't add more then 20 questions").build();
        }
        addQuestionDTO.getQuestion().setQuiz(quiz);
        quiz.getQuestions().add(addQuestionDTO.getQuestion());
        Quiz updatedQuiz=quizRepo.save(quiz);
        return GetQuizResponseDTO.builder().message("success").quizId(updatedQuiz.getQuizId())
                .quizTitle(updatedQuiz.getTitle())
                .questionDTOS(updatedQuiz.getQuestions().stream().map(question -> QuestionDTO.builder()
                        .questionId(question.getQuestionId())
                        .question(question.getQuestion())
                        .options(question.getOptions())
                        .correctAnswer(question.getCorrectAnswer())
                        .point(question.getPoint())
                        .build()).toList())
                .build();
    }
    public GetQuizResponseDTO editQuestionService(EditQuestionDTO editQuestionDTO) {
        Quiz quiz= quizRepo.findById(editQuestionDTO.getQuizId()).orElse(null);
        if (quiz==null){
            return GetQuizResponseDTO.builder().message("invalid quiz").build();
        }
        if (!questionRepo.existsById(editQuestionDTO.getQuestionId())){
            return GetQuizResponseDTO.builder().message("invalid  question").build();
        }
        Collection<Question> q= new ArrayList<>(quiz.getQuestions().stream().filter(question -> question.getQuestionId() != editQuestionDTO.getQuestionId()).toList());
        editQuestionDTO.getQuestion().setQuiz(quiz);
        q.add(editQuestionDTO.getQuestion());
        quiz.setQuestions(q);
        Quiz updatedQuiz= quizRepo.save(quiz);
        return GetQuizResponseDTO.builder().message("success").quizId(updatedQuiz.getQuizId())
                .quizTitle(updatedQuiz.getTitle())
                .questionDTOS(updatedQuiz.getQuestions().stream().map(question -> QuestionDTO.builder()
                        .questionId(question.getQuestionId())
                        .question(question.getQuestion())
                        .options(question.getOptions())
                        .correctAnswer(question.getCorrectAnswer())
                        .point(question.getPoint())
                        .build()).toList())
                .build();


    }

    public GetQuizResponseDTO editQuizService(long quizId,String title) {
        Quiz quiz= quizRepo.findById(quizId).orElse(null);
        if (quiz==null){
            return GetQuizResponseDTO.builder().message("invalid quiz").build();
        }
        quiz.setTitle(title);
        Quiz updatedQuiz= quizRepo.save(quiz);
        return GetQuizResponseDTO.builder().message("success").quizId(updatedQuiz.getQuizId())
                .quizTitle(updatedQuiz.getTitle())
                .questionDTOS(updatedQuiz.getQuestions().stream().map(question -> QuestionDTO.builder()
                        .questionId(question.getQuestionId())
                        .question(question.getQuestion())
                        .options(question.getOptions())
                        .correctAnswer(question.getCorrectAnswer())
                        .point(question.getPoint())
                        .build()).toList())
                .build();
    }
}
