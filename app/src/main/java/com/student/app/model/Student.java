package com.student.app.model;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Student {

    private Integer id;

    private String name;

    private String email;

    private String course;
}