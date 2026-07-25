package com.illuminatijoe.quizzardappapi.repositories;

import com.illuminatijoe.quizzardappapi.domain.Exam;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ExamRepository extends JpaRepository<Exam, Long> {
    List<Exam> findByUserUsername(String username);

    Optional<Exam> findByIdAndUserUsername(Long examId, String username);
}
