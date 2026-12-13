package com.quiz_app.quiz_service.feign;

import com.quiz_app.quiz_service.dto.QuestionDTO;
import com.quiz_app.quiz_service.model.Answer;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient("QUESTION-SERVICE")
public interface QuestionClient {
    @GetMapping("questions/generate")
    public ResponseEntity<List<Integer>> generateQuestions(@RequestParam String category,
                                                           @RequestParam Integer numQ);
    @PostMapping("questions/by-ids")
    public ResponseEntity<List<QuestionDTO>> getQuestions(@RequestBody List<Integer> questionIds);
    @PostMapping("questions/score")
    public ResponseEntity<Integer> submitQuiz(@RequestBody List<Answer> userAnswer);
}
