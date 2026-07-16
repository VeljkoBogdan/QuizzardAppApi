package com.illuminatijoe.quizzardappapi.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity(name = "flashcard")
@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Flashcard {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String term, definition;

    @ManyToOne
    @JoinColumn(name = "flashcard_set_id")
    @ToString.Exclude
    private FlashcardSet flashcardSet;
}
