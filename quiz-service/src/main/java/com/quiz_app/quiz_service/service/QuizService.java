package com.quiz_app.quiz_service.service;

import com.quiz_app.quiz_service.dto.QuestionDTO;
import com.quiz_app.quiz_service.model.Answer;
import com.quiz_app.quiz_service.model.Quiz;
import com.quiz_app.quiz_service.repo.QuizRepo;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;

@Service
@AllArgsConstructor
public class QuizService {
    private final QuizRepo quizRepo;



    public ResponseEntity<String> createQuiz(String title, String category,int numQ)
    {
//        Quiz quiz = new Quiz();
//        quiz.setTitle(title);
//        List<Question> questions = questionRepo.findRandomQuestionsByCategory(category, numQ);
//        quiz.setQuestions(questions);
//        quizRepo.save(quiz);
        return ResponseEntity.status(HttpStatus.CREATED).body("Quiz Created Successfully");

    }
    public ResponseEntity<List<QuestionDTO>> getQuiz(Integer id)
    {
       Quiz quiz = quizRepo.findById(id).orElseThrow(()-> new RuntimeException("quiz not found"));
       List<QuestionDTO> questions = quiz.getQuestions();


       return ResponseEntity.ok(questions);
    }

    public ResponseEntity<Integer> calculateResult(Integer id, List<Answer> answers) {
        int result = 0;
        return ResponseEntity.ok(result);
    }
}
