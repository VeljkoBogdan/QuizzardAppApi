package com.illuminatijoe.quizzardappapi.repositories;

import com.illuminatijoe.quizzardappapi.domain.FlashcardSet;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FlashcardSetRepository extends JpaRepository<FlashcardSet, Long> {
    List<FlashcardSet> findByUserId(Long userId);

    Optional<FlashcardSet> findByIdAndUserId(Long id, Long userId);

    Optional<FlashcardSet> findByIdAndUserUsername(Long id, String username);

    List<FlashcardSet> findByUserUsername(String username);
}
