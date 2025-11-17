package com.gdomcasb.aad.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString


public class Module {
    Integer id;
    String code;
    String name;
    int hours;
}

