package com.quiz_app.question_service.controller;

import com.quiz_app.question_service.dto.QuestionDTO;
import com.quiz_app.question_service.model.Answer;
import com.quiz_app.question_service.model.Question;
import com.quiz_app.question_service.service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("question")
public class QuestionController {
    @Autowired
    QuestionService questionService;

    @GetMapping
    public ResponseEntity<List<Question>> getAllQuestions()
    {
        return questionService.getAllQuestions();
    }

    @PostMapping
    public ResponseEntity<Question> addQuestion(@RequestBody Question question)
    {
        return questionService.addQuestion(question);
    }

    @GetMapping("category")
    public ResponseEntity<List<Question>> getQuestionByCategory(@RequestParam String category)
    {
        return questionService.getQuestionsByCategory(category);
    }
    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteQuestionByID(@PathVariable Integer id)
    {
        return questionService.deleteQuestionById(id);
    }
    @PutMapping("{id}")
    public ResponseEntity<Question> updateQuestion(@PathVariable Integer id , @RequestBody Question updatedQuestion)
    {
        return questionService.updateQuestion(id, updatedQuestion);
    }

    @GetMapping("generate")
        public ResponseEntity<List<Integer>> generateQuestionIds(@RequestParam String category,
                                                     @RequestParam Integer numQ)
    {
        return questionService.generateQuestionIds(category, numQ);
    }
    @PostMapping("generate")
    public ResponseEntity<List<QuestionDTO>> generateQuestions(@RequestBody List<Integer> questionIds)
    {
        return questionService.generateQuestions(questionIds);
    }
    @PostMapping("getScore")
    public ResponseEntity<Integer> submitQuiz(@RequestBody List<Answer> userAnswer)
    {
        return questionService.calculateResult(userAnswer);
    }
}
