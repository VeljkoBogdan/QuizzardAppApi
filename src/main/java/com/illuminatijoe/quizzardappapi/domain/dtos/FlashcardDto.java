package com.illuminatijoe.quizzardappapi.domain.dtos;

import com.illuminatijoe.quizzardappapi.domain.Flashcard;

public record FlashcardDto(Long id, String term, String definition) {
    public static FlashcardDto fromEntity(Flashcard flashcard) {
        return new FlashcardDto(flashcard.getId(), flashcard.getTerm(), flashcard.getDefinition());
    }
}
