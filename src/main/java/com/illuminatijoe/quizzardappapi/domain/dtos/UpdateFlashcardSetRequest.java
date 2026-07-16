package com.illuminatijoe.quizzardappapi.domain.dtos;

import java.util.List;

public record UpdateFlashcardSetRequest(
        String title, String description, List<UpdateFlashcardRequest> flashcards) {}
