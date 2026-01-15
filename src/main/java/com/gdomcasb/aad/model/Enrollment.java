package com.gdomcasb.aad.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;


@Data
@Entity
@Table(name = "enrollments")
public class Enrollment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long enrollmentId;

    @ManyToOne(fetch = FetchType.LAZY)
    @NotNull(message = "Student cannot be null")
    @JoinColumn(name = "student_id", referencedColumnName = "studentId")
    private Student student;

    @ManyToOne(fetch = FetchType.LAZY)
    @NotNull(message = "Module cannot be null")
    @JoinColumn(name = "module_id", referencedColumnName = "moduleId")
    private Module module;

    private LocalDate date;

    private LocalDate enrollmentDate;

    private Integer finalGrade;
}
