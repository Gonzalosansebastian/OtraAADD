package com.gdomcasb.aad.model;

import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table(name = "modules")
public class Module {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true)
    private String code;
    private String name;
    private int hours;
    @OneToMany(mappedBy = "module", cascade = CascadeType.ALL)
    private List<Enrollment> enrollments = new ArrayList<>();
}

