package com.gdomcasb.aad.model;


import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;


@Data
@ToString
@NoArgsConstructor

public class Student {
    int dni;
    String name;
    String email;

    public Student(int dni, String name, String email) {
        this.dni = dni;
        this.name = name;
        this.email = email;
    }


}
