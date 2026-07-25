package com.illuminatijoe.quizzardappapi.domain.dtos;

import com.illuminatijoe.quizzardappapi.domain.ExamQuestion;

public record ExamQuestionDto(Long id, String question, String answer) {
    public static ExamQuestionDto fromEntity(ExamQuestion examQuestion) {
        return new ExamQuestionDto(
                examQuestion.getId(), examQuestion.getQuestion(), examQuestion.getAnswer());
    }
}
