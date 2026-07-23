package com.illuminatijoe.quizzardappapi.repositories;

import com.illuminatijoe.quizzardappapi.domain.ExamQuestion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExamQuestionRepository extends JpaRepository<ExamQuestion, Long> {
}
