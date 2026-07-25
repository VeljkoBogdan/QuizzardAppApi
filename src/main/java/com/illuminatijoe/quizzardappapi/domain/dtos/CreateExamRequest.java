package com.illuminatijoe.quizzardappapi.domain.dtos;

import java.util.List;

public record CreateExamRequest(
        String title, String description, List<CreateExamQuestionRequest> examQuestionRequests) {}
