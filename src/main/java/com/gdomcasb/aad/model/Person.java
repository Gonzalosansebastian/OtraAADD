package com.gdomcasb.aad.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Person {

    private String dni;
    private String name;
    private String surname;


//    public Person(int dni, String name, String surname) {
//        this.dni = dni;
//        this.name = name;
//        this.surname = surname;
//    }


}
