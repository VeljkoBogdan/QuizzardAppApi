package com.illuminatijoe.quizzardappapi.domain;

import jakarta.persistence.*;
import lombok.*;

@Entity(name = "exam_question")
@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ExamQuestion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String question;
    private String answer;

    @ManyToOne
    @JoinColumn(name = "exam_id")
    @ToString.Exclude
    private Exam exam;
}
