package com.illuminatijoe.quizzardappapi.controllers;

import com.illuminatijoe.quizzardappapi.domain.dtos.CreateExamRequest;
import com.illuminatijoe.quizzardappapi.domain.dtos.ExamDto;
import com.illuminatijoe.quizzardappapi.domain.dtos.ExamQuestionDto;
import com.illuminatijoe.quizzardappapi.domain.dtos.UpdateExamRequest;
import com.illuminatijoe.quizzardappapi.services.ExamService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
public class ExamController {
    @Autowired
    ExamService examService;

    @GetMapping("/exams")
    ResponseEntity<List<ExamDto>> getAllFromUser(Authentication auth) {
        return ResponseEntity.ok(examService.getAllFromUserUsername(auth.getName()));
    }

    @GetMapping("/exams/{id}")
    ResponseEntity<ExamDto> getOne(@PathVariable Long id, Authentication auth) {
        return examService.getOne(id, auth.getName()).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound()
                .build());
    }

    @PostMapping("/exams")
    ResponseEntity<ExamDto> add(@RequestBody CreateExamRequest request, Authentication auth) {
        ExamDto exam = examService.add(request, auth.getName());
        return ResponseEntity.status(HttpStatus.CREATED).body(exam);
    }

    @PutMapping("/exams/{id}")
    ResponseEntity<ExamDto> update(
            @RequestBody UpdateExamRequest updateRequest, @PathVariable Long id, Authentication auth) {
        ExamDto exam = examService.update(updateRequest, id, auth.getName());
        return ResponseEntity.ok(exam);
    }

    @DeleteMapping("/exams/{id}")
    ResponseEntity<?> delete(@PathVariable Long id, Authentication auth) {
        examService.delete(id, auth.getName());
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/exams/{id}/exam_questions")
    ResponseEntity<List<ExamQuestionDto>> getExamQuestions(@PathVariable Long id, Authentication auth) {
        List<ExamQuestionDto> examQuestions = examService.getExamQuestions(id, auth.getName());
        return ResponseEntity.ok(examQuestions);
    }
}
