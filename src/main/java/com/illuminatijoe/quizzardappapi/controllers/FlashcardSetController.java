package com.illuminatijoe.quizzardappapi.controllers;

import com.illuminatijoe.quizzardappapi.domain.Flashcard;
import com.illuminatijoe.quizzardappapi.domain.FlashcardSet;
import com.illuminatijoe.quizzardappapi.domain.User;
import com.illuminatijoe.quizzardappapi.domain.dtos.CreateFlashcardSetRequest;
import com.illuminatijoe.quizzardappapi.domain.dtos.FlashcardDto;
import com.illuminatijoe.quizzardappapi.domain.dtos.FlashcardSetDto;
import com.illuminatijoe.quizzardappapi.domain.dtos.UpdateFlashcardSetRequest;
import com.illuminatijoe.quizzardappapi.repositories.FlashcardSetRepository;
import com.illuminatijoe.quizzardappapi.repositories.UserRepository;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class FlashcardSetController {
    @Autowired FlashcardSetRepository repository;
    @Autowired UserRepository userRepository;

    @GetMapping("/flashcard_sets")
    ResponseEntity<List<FlashcardSetDto>> getAllByUserId(Authentication auth) {
        User currentUser = userRepository.findByUsername(auth.getName()).orElseThrow();
        return ResponseEntity.ok(
                repository.findByUserId(currentUser.getId()).stream()
                        .map(FlashcardSetDto::fromEntity)
                        .toList());
    }

    @GetMapping("/flashcard_sets/{set_id}")
    ResponseEntity<?> getOne(@PathVariable Long set_id, Authentication auth) {
        User currentUser = userRepository.findByUsername(auth.getName()).orElseThrow();
        return ResponseEntity.ok(
                repository.findByIdAndUserId(set_id, currentUser.getId()).stream()
                        .map(FlashcardSetDto::fromEntity)
                        .toList());
    }

    @PostMapping("/flashcard_sets")
    ResponseEntity<?> add(@RequestBody CreateFlashcardSetRequest request, Authentication auth) {
        User currentUser = userRepository.findByUsername(auth.getName()).orElseThrow();

        FlashcardSet flashcardSet =
                FlashcardSet.builder()
                        .title(request.title())
                        .description(request.description())
                        .user(currentUser)
                        .build();

        if (request.flashcards() != null) {
            request.flashcards()
                    .forEach(
                            cardRequest -> {
                                Flashcard flashcard =
                                        Flashcard.builder()
                                                .term(cardRequest.term())
                                                .definition(cardRequest.definition())
                                                .build();
                                flashcardSet.addFlashcard(flashcard);
                            });
        }

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(FlashcardSetDto.fromEntity(repository.save(flashcardSet)));
    }

    @PutMapping("/flashcard_sets/{id}")
    ResponseEntity<?> update(
            @PathVariable Long id,
            @RequestBody UpdateFlashcardSetRequest updateRequest,
            Authentication auth) {
        User currentUser = userRepository.findByUsername(auth.getName()).orElseThrow();

        return repository
                .findByIdAndUserId(id, currentUser.getId())
                .map(
                        existingSet -> {
                            existingSet.setTitle(updateRequest.title());
                            existingSet.setDescription(updateRequest.description());

                            existingSet.getFlashcards().clear();
                            if (updateRequest.flashcards() != null) {
                                updateRequest
                                        .flashcards()
                                        .forEach(
                                                flashcardRequest -> {
                                                    Flashcard flashcard =
                                                            Flashcard.builder()
                                                                    .term(flashcardRequest.term())
                                                                    .definition(
                                                                            flashcardRequest
                                                                                    .definition())
                                                                    .build();
                                                    existingSet.addFlashcard(flashcard);
                                                });
                            }
                            FlashcardSet saved = repository.save(existingSet);
                            return ResponseEntity.ok(FlashcardSetDto.fromEntity(saved));
                        })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/flashcard_sets/{id}")
    ResponseEntity<?> delete(@PathVariable Long id, Authentication auth) {
        User currentUser = userRepository.findByUsername(auth.getName()).orElseThrow();

        return repository
                .findByIdAndUserId(id, currentUser.getId())
                .map(
                        set -> {
                            repository.delete(set);
                            return ResponseEntity.noContent().build();
                        })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/flashcard_sets/{id}/flashcards")
    ResponseEntity<List<FlashcardDto>> getFlashcards(@PathVariable Long id, Authentication auth) {
        User currentUser = userRepository.findByUsername(auth.getName()).orElseThrow();

        return repository
                .findByIdAndUserId(id, currentUser.getId())
                .map(
                        set -> {
                            List<FlashcardDto> flashcardDtos =
                                    set.getFlashcards().stream()
                                            .map(FlashcardDto::fromEntity)
                                            .toList();
                            return ResponseEntity.ok(flashcardDtos);
                        })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
