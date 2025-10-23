package com.examly.springapp.Entity;

import javax.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

import com.examly.springapp.model.Interview;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Entity
@Table(name = "interview_feedback")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class InterviewFeedback {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // 🔗 Link to Interview table
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "interview_id", nullable = false)
    private Interview interview;

    // 🔗 The interviewer (who gave the feedback)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "interviewer_id", nullable = false)
    private UserEntity interviewer;

    // 🔗 The candidate (user being interviewed)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;

    @Column(name = "overall_rating")
    private Integer overallRating;

    @Column(name = "technical_skills_rating")
    private Integer technicalSkillsRating;

    @Column(name = "communication_rating")
    private Integer communicationRating;

    @Column(name = "cultural_fit_rating")
    private Integer culturalFitRating;

    @Column(name = "problem_solving_rating")
    private Integer problemSolvingRating;

    @Column(columnDefinition = "TEXT")
    private String strengths;

    @Column(columnDefinition = "TEXT")
    private String weaknesses;

    @Column(columnDefinition = "TEXT")
    private String detailedFeedback;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Recommendation recommendation;

    @Column(name = "would_interview_again")
    private Boolean wouldInterviewAgain;

    @Column(name = "submitted_date")
    private LocalDateTime submittedDate = LocalDateTime.now();

    public enum Recommendation {
        STRONG_HIRE, HIRE, NO_HIRE, STRONG_NO_HIRE
    }
}
