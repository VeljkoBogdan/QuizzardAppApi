package com.illuminatijoe.quizzardappapi.domain.dtos;

import com.illuminatijoe.quizzardappapi.domain.FlashcardSet;
import java.util.List;

public record FlashcardSetDto(Long id, String title, String description, List<FlashcardDto> flashcards) {
    public static FlashcardSetDto fromEntity(FlashcardSet flashcardSet) {
        return new FlashcardSetDto(
                flashcardSet.getId(),
                flashcardSet.getTitle(),
                flashcardSet.getDescription(),
                flashcardSet.getFlashcards().stream()
                        .map(FlashcardDto::fromEntity)
                        .toList());
    }
}
