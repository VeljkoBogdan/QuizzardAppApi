package com.illuminatijoe.quizzardappapi.services;

import com.illuminatijoe.quizzardappapi.domain.Exam;
import com.illuminatijoe.quizzardappapi.domain.ExamQuestion;
import com.illuminatijoe.quizzardappapi.domain.User;
import com.illuminatijoe.quizzardappapi.domain.dtos.CreateExamRequest;
import com.illuminatijoe.quizzardappapi.domain.dtos.ExamDto;
import com.illuminatijoe.quizzardappapi.domain.dtos.ExamQuestionDto;
import com.illuminatijoe.quizzardappapi.domain.dtos.UpdateExamRequest;
import com.illuminatijoe.quizzardappapi.exceptions.ResourceNotFoundException;
import com.illuminatijoe.quizzardappapi.repositories.ExamRepository;
import com.illuminatijoe.quizzardappapi.repositories.UserRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Optional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ExamService {
    private final ExamRepository examRepository;
    private final UserRepository userRepository;

    public List<ExamDto> getAllFromUserUsername(String username) {
        return examRepository.findByUserUsername(username).stream()
                .map(ExamDto::fromEntity)
                .toList();
    }

    public Optional<ExamDto> getOne(Long id, String username) {
        return examRepository.findByIdAndUserUsername(id, username).map(ExamDto::fromEntity);
    }

    public ExamDto add(CreateExamRequest request, String username) {
        User currentUser = userRepository.findByUsername(username).orElseThrow();

        Exam exam = Exam.builder()
                .title(request.title())
                .description(request.description())
                .user(currentUser)
                .build();

        if (request.examQuestionRequests() != null) {
            request.examQuestionRequests().forEach(createExamQuestionRequest -> {
                ExamQuestion examQuestion = ExamQuestion.builder()
                        .question(createExamQuestionRequest.question())
                        .answer(createExamQuestionRequest.answer())
                        .build();
                exam.addExamQuestion(examQuestion);
            });
        }

        return ExamDto.fromEntity(exam);
    }

    @Transactional
    public ExamDto update(UpdateExamRequest updateRequest, Long id, String username) {
        Exam existingExam =
                examRepository.findByIdAndUserUsername(id, username).orElseThrow(EntityNotFoundException::new);

        existingExam.setTitle(updateRequest.title());
        existingExam.setDescription(updateRequest.description());

        existingExam.getExamQuestions().clear();
        if (updateRequest.examQuestions() != null) {
            updateRequest.examQuestions().forEach(examQuestionRequest -> {
                ExamQuestion examQuestion = ExamQuestion.builder()
                        .question(examQuestionRequest.question())
                        .answer(examQuestionRequest.answer())
                        .build();
                existingExam.addExamQuestion(examQuestion);
            });
        }

        Exam savedExam = examRepository.save(existingExam);
        return ExamDto.fromEntity(savedExam);
    }

    public void delete(Long id, String username) {
        Exam exam = examRepository
                .findByIdAndUserUsername(id, username)
                .orElseThrow(() -> new ResourceNotFoundException("Exam not found"));
        examRepository.delete(exam);
    }

    public List<ExamQuestionDto> getExamQuestions(Long id, String username) {
        Exam exam = examRepository
                .findByIdAndUserUsername(id, username)
                .orElseThrow(() -> new ResourceNotFoundException("Exam not found"));
        return exam.getExamQuestions().stream().map(ExamQuestionDto::fromEntity).toList();
    }
}
