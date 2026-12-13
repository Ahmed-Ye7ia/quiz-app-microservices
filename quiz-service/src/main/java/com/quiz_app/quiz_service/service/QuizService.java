package com.quiz_app.quiz_service.service;

import com.quiz_app.quiz_service.dto.QuestionDTO;
import com.quiz_app.quiz_service.feign.QuestionClient;
import com.quiz_app.quiz_service.model.Answer;
import com.quiz_app.quiz_service.model.Quiz;
import com.quiz_app.quiz_service.repo.QuizRepo;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Service
@AllArgsConstructor
public class QuizService {
    private final QuizRepo quizRepo;
    private final QuestionClient questionClient;


    public ResponseEntity<String> createQuiz(String title, String category,int numQ)
    {
        Quiz quiz = new Quiz();
        quiz.setTitle(title);
        List<Integer> questionIds = questionClient.generateQuestions(category, numQ).getBody();
        if (questionIds == null || questionIds.isEmpty())
        {
            return ResponseEntity.badRequest().body("Failed to generate question IDs");
        }
        quiz.setQuestionIds(questionIds);
        quizRepo.save(quiz);
        return ResponseEntity.status(HttpStatus.CREATED).body("Quiz Created Successfully");

    }
    public ResponseEntity<List<QuestionDTO>> getQuiz(Integer id)
    {
       Quiz quiz = quizRepo.findById(id).orElseThrow(()-> new RuntimeException("quiz not found"));
       List<Integer> questionIds = quiz.getQuestionIds();
       List<QuestionDTO> questionDTOS = questionClient.getQuestions(questionIds).getBody();
        if (questionDTOS == null)
        {
            return ResponseEntity.badRequest().build();
        }
       return ResponseEntity.ok(questionDTOS);
    }

    public ResponseEntity<Integer> calculateResult(List<Answer> answers) {
        Integer result = questionClient.submitQuiz(answers).getBody();
        return ResponseEntity.ok(result);
    }
}
