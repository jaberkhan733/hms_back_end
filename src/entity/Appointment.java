package com.hospital.hms.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(
        name = "appointment",
        uniqueConstraints = @UniqueConstraint(
                columnNames = {"doctor_id", "appt_date", "appt_time"}
        )
)
@Data @NoArgsConstructor @AllArgsConstructor @Builder
public class Appointment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long apptId;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "doctor_id", nullable = false)
    private Doctor doctor;

    @Column(nullable = false)
    private LocalDate apptDate;

    @Column(nullable = false)
    private LocalTime apptTime;

    // Scheduled, Completed, Cancelled, No-Show
    @Column(length = 20)
    private String status = "Scheduled";

    @Column(columnDefinition = "TEXT")
    private String notes;
}