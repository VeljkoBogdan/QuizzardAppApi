package com.illuminatijoe.quizzardappapi.domain.dtos;

import com.illuminatijoe.quizzardappapi.domain.Exam;
import java.util.List;

public record ExamDto(Long id, String title, String description, List<ExamQuestionDto> examQuestions) {
    public static ExamDto fromEntity(Exam exam) {
        return new ExamDto(
                exam.getId(),
                exam.getTitle(),
                exam.getDescription(),
                exam.getExamQuestions().stream()
                        .map(ExamQuestionDto::fromEntity)
                        .toList());
    }
}
