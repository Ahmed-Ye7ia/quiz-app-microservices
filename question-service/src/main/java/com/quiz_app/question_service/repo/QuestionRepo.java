package com.quiz_app.question_service.repo;

import com.quiz_app.question_service.model.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface QuestionRepo extends JpaRepository<Question, Integer>{
    List<Question> findByCategoryIgnoreCase(String category);

    @Query(value = "SELECT q.id from question q where q.category = :category " +
            "ORDER BY RANDOM() LIMIT :numQ"
            , nativeQuery = true )
    List<Integer> findRandomQuestionsByCategory(String category, int numQ);
}