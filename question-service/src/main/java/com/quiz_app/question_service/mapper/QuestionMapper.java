package com.quiz_app.question_service.mapper;
import com.quiz_app.question_service.dto.QuestionDTO;
import com.quiz_app.question_service.model.Question;
import org.mapstruct.Mapper;


@Mapper(componentModel = "spring")

public interface QuestionMapper {

    QuestionDTO toDTO(Question question);

    Question toEntity(QuestionDTO dto);
}
