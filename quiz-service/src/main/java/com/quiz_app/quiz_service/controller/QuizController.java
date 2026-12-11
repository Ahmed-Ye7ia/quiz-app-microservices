package com.quiz_app.quiz_service.controller;

import com.quiz_app.quiz_service.dto.QuestionDTO;
import com.quiz_app.quiz_service.dto.QuizDTO;
import com.quiz_app.quiz_service.model.Answer;
import com.quiz_app.quiz_service.service.QuizService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("quiz")
public class QuizController {
    @Autowired
    QuizService quizService;

    @PostMapping()
    public ResponseEntity<String> createQuiz(@RequestBody QuizDTO quizDTO)
    {
        return quizService.createQuiz(quizDTO.getTitle(), quizDTO.getCategory(), quizDTO.getNumQuestions());
    }

    @GetMapping("{id}")
    public ResponseEntity<List<QuestionDTO>> getQuiz(@PathVariable Integer id)
    {
        return quizService.getQuiz(id);
    }

    @PostMapping("submit/{id}")
    public ResponseEntity<Integer> submitQuiz(@PathVariable Integer id, @RequestBody List<Answer> answer)
    {
        return quizService.calculateResult(id, answer);
    }
}
