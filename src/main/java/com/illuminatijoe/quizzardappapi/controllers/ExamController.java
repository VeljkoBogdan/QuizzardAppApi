package com.illuminatijoe.quizzardappapi.controllers;

import com.illuminatijoe.quizzardappapi.domain.Exam;
import com.illuminatijoe.quizzardappapi.domain.ExamQuestion;
import com.illuminatijoe.quizzardappapi.domain.User;
import com.illuminatijoe.quizzardappapi.domain.dtos.CreateExamRequest;
import com.illuminatijoe.quizzardappapi.domain.dtos.ExamDto;
import com.illuminatijoe.quizzardappapi.domain.dtos.ExamQuestionDto;
import com.illuminatijoe.quizzardappapi.domain.dtos.UpdateExamRequest;
import com.illuminatijoe.quizzardappapi.repositories.ExamRepository;
import com.illuminatijoe.quizzardappapi.repositories.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class ExamController {
    @Autowired ExamRepository examRepository;
    @Autowired UserRepository userRepository;

    @GetMapping("/exams")
    ResponseEntity<List<ExamDto>> getAllFromUser(Authentication auth) {
        return ResponseEntity.ok(
                examRepository.findByUserUsername(auth.getName()).stream()
                        .map(ExamDto::fromEntity)
                        .toList());
    }

    @GetMapping("/exams/{id}")
    ResponseEntity<ExamDto> getOne(@PathVariable Long id, Authentication auth) {
        return examRepository
                .findByIdAndUserUsername(id, auth.getName())
                .map(ExamDto::fromEntity)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping("/exams")
    ResponseEntity<?> add(@RequestBody CreateExamRequest request, Authentication auth) {
        User currentUser = userRepository.findByUsername(auth.getName()).orElseThrow();

        Exam exam =
                Exam.builder()
                        .title(request.title())
                        .description(request.description())
                        .user(currentUser)
                        .build();

        if (request.examQuestionRequests() != null) {
            request.examQuestionRequests()
                    .forEach(
                            createExamQuestionRequest -> {
                                ExamQuestion examQuestion =
                                        ExamQuestion.builder()
                                                .question(createExamQuestionRequest.question())
                                                .answer(createExamQuestionRequest.answer())
                                                .build();
                                exam.addExamQuestion(examQuestion);
                            });
        }

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ExamDto.fromEntity(examRepository.save(exam)));
    }

    @PutMapping("/exams/{id}")
    ResponseEntity<?> update(
            @RequestBody UpdateExamRequest updateRequest,
            @PathVariable Long id,
            Authentication auth) {
        return examRepository
                .findByIdAndUserUsername(id, auth.getName())
                .map(
                        existingExam -> {
                            existingExam.setTitle(updateRequest.title());
                            existingExam.setDescription(updateRequest.description());

                            existingExam.getExamQuestions().clear();
                            if (updateRequest.examQuestions() != null) {
                                updateRequest
                                        .examQuestions()
                                        .forEach(
                                                examQuestionRequest -> {
                                                    ExamQuestion examQuestion =
                                                            ExamQuestion.builder()
                                                                    .question(
                                                                            examQuestionRequest
                                                                                    .question())
                                                                    .answer(
                                                                            examQuestionRequest
                                                                                    .answer())
                                                                    .build();
                                                    existingExam.addExamQuestion(examQuestion);
                                                });
                            }

                            Exam savedExam = examRepository.save(existingExam);
                            return ResponseEntity.ok(ExamDto.fromEntity(savedExam));
                        })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/exams/{id}")
    ResponseEntity<?> delete(@PathVariable Long id, Authentication auth) {
        Exam exam =
                examRepository
                        .findByIdAndUserUsername(id, auth.getName())
                        .orElseThrow(EntityNotFoundException::new);
        examRepository.delete(exam);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/exams/{id}/exam_questions")
    ResponseEntity<List<ExamQuestionDto>> getExamQuestions(
            @PathVariable Long id, Authentication auth) {
        Exam exam =
                examRepository
                        .findByIdAndUserUsername(id, auth.getName())
                        .orElseThrow(EntityNotFoundException::new);
        return ResponseEntity.ok(
                exam.getExamQuestions().stream().map(ExamQuestionDto::fromEntity).toList());
    }
}
