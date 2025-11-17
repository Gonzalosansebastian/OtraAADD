package com.gdomcasb.aad.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.time.LocalDate;


@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Enrollment {
    Integer id;
    Integer studentId;
    Integer moduleId;
    LocalDate date;
}
