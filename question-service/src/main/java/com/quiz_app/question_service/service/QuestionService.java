package com.quiz_app.question_service.service;

import com.quiz_app.question_service.dto.QuestionDTO;
import com.quiz_app.question_service.mapper.QuestionMapper;
import com.quiz_app.question_service.model.Answer;
import com.quiz_app.question_service.model.Question;
import com.quiz_app.question_service.repo.QuestionRepo;
import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Service
@AllArgsConstructor
public class QuestionService {
    private final QuestionRepo questionRepo;
    private final QuestionMapper questionMapper;
    public ResponseEntity<List<Question>> getAllQuestions()
    {
        return ResponseEntity.ok(questionRepo.findAll());
    }
    public ResponseEntity<Question> addQuestion(Question question) {
        return ResponseEntity.status(HttpStatus.CREATED).body(questionRepo.save(question));
    }
    public ResponseEntity<List<Question>> getQuestionsByCategory(String category) {
        return ResponseEntity.ok(questionRepo.findByCategoryIgnoreCase(category));
    }
    public ResponseEntity<String> deleteQuestionById(Integer id)
    {
        try {
            questionRepo.deleteById(id);
            return ResponseEntity.ok("Question deleted successfully");
        }catch (Exception e)
        {
            e.printStackTrace();
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Question Not Found");
    }
    public ResponseEntity<Question> updateQuestion(Integer id, Question newQuestion)  {
        try {
            Question existingQuestion = questionRepo.findById(id).orElseThrow(
                    () -> new RuntimeException("Question not found"));
            existingQuestion.setQuestionTitle(newQuestion.getQuestionTitle());
            existingQuestion.setDifficultyLevel((newQuestion.getDifficultyLevel()));
            existingQuestion.setRightAnswer(newQuestion.getRightAnswer());
            questionRepo.save(existingQuestion);
            return ResponseEntity.ok(existingQuestion);
        }catch (Exception e)
        {
            e.printStackTrace();
        }
        return new ResponseEntity<>(new Question(), HttpStatus.BAD_REQUEST);

    }
    public ResponseEntity<List<Integer>> generateQuestionIds(String category, Integer numQ)
    {
        if (numQ == null || numQ <= 0) 
        {
            return ResponseEntity.badRequest().build();
        }
        List<Integer> questionIds = questionRepo.findRandomQuestionsByCategory(category, numQ);
        return ResponseEntity.ok(questionIds);
    }
    public ResponseEntity<List<QuestionDTO>> getQuestions(List<Integer> questionIds)
    {
        List<Question> questions = questionRepo.findAllById(questionIds);
        List<QuestionDTO> questionDTOs = questions.stream()
                .map(questionMapper::toDTO)
                .toList();

        return ResponseEntity.ok(questionDTOs);
    }

    public ResponseEntity<Integer> calculateResult(List<Answer> userAnswers) {
        if (userAnswers == null) 
        {
            return ResponseEntity.badRequest().build();
        }
        if (userAnswers.isEmpty()) 
        {
            return ResponseEntity.ok(0);
        }

        int right = 0;
        for (Answer answer : userAnswers)
        {
            Question question = questionRepo.findById(answer.getId()).get();
            if (answer.getUserAnswer().equals(question.getRightAnswer()))
                right++;
        }
        return ResponseEntity.ok(right);
    }
}
