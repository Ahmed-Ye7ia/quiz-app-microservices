package com.quiz_app.question_service.model;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Answer {
    private Integer id;
    private String userAnswer;
}
