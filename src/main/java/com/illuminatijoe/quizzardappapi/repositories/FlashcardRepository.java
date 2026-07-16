package com.illuminatijoe.quizzardappapi.repositories;

import com.illuminatijoe.quizzardappapi.domain.Flashcard;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FlashcardRepository extends JpaRepository<Flashcard, Long> {}
