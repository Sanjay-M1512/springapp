package com.examly.springapp.model;

import lombok.*;
import javax.persistence.*;
import java.time.LocalDate;

import com.examly.springapp.Entity.UserEntity;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})
@Entity
@Table(name = "interviews")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Interview {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user; // Link interview to user

    @Column(name = "candidateName", nullable = false)
    private String candidateName;

    @Column(name = "interviewerName")
    private String interviewerName;

    @Column(name = "jobTitle")
    private String jobTitle;

    @Column(name = "companyName")
    private String companyName;

    @Column(name = "interviewDate", nullable = false)
    private LocalDate interviewDate;

    @Column(name = "interviewType")
    private String interviewType; // VIDEO, IN_PERSON, PHONE, etc.

    @Column(name = "status")
    private String status; // SCHEDULED, COMPLETED, etc.

    @Column(name = "feedback", columnDefinition = "TEXT")
    private String feedback;

    // ✅ New fields
    @Column(name = "meeting_link", length = 500)
    private String meetingLink; // For VIDEO interviews

    @Column(name = "venue", length = 500)
    private String venue; // For IN_PERSON interviews

    @Column(name = "time_slot", length = 50)
    private String timeSlot; // Example: "11:00 - 11:30"
}
