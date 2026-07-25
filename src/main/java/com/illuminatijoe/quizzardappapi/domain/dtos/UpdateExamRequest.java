package com.illuminatijoe.quizzardappapi.domain.dtos;

import java.util.List;

public record UpdateExamRequest(
        String title, String description, List<UpdateExamQuestionRequest> examQuestions) {}
