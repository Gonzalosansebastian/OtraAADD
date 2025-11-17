package com.gdomcasb.aad.model;


import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.List;


@Data
@ToString
@NoArgsConstructor


public class Student {
    Integer id;
    String nif;
    String name;
    String email;
    String course;
    List<Module> modules;

    public Student(Integer id, String nif, String name, String email, String course, List<Module> modules) {
        this.id = id;
        this.nif = nif;
        this.name = name;
        this.email = email;
        this.course = course;
        this.modules = modules;
    }


}
