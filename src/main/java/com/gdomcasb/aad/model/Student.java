package com.gdomcasb.aad.model;


import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;


@Data
@ToString
@NoArgsConstructor

public class Student extends Person {


    public Student(int dni, String name, String email) {
        super(dni, name, email);
    }


}
