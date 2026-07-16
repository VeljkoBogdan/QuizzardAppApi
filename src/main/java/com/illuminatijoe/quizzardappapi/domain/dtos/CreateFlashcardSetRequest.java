package com.illuminatijoe.quizzardappapi.domain.dtos;

import java.util.List;

public record CreateFlashcardSetRequest(
        String title, String description, List<CreateFlashcardRequest> flashcards) {}
