package com.examly.springapp.Entity;

import javax.persistence.*;

import com.examly.springapp.model.Interview;

import lombok.*;

@Entity
@Table(name = "interview_participants", uniqueConstraints = {
        @UniqueConstraint(columnNames = {"interview_id", "user_id"})
})
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class InterviewParticipant {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "interview_id", nullable = false)
    private Interview interview;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    @Column(name = "is_required", nullable = false)
    private Boolean isRequired = true;

    @Enumerated(EnumType.STRING)
    @Column(name = "attendance_status", nullable = false)
    private AttendanceStatus attendanceStatus = AttendanceStatus.PENDING;

    public enum Role {
        INTERVIEWER, OBSERVER, COORDINATOR
    }

    public enum AttendanceStatus {
        PENDING, CONFIRMED, DECLINED, ATTENDED, NO_SHOW
    }
}
