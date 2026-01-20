package org.example.assigment4.model;

import lombok.AllArgsConstructor;

import lombok.EqualsAndHashCode;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
public class Student extends Person {

    private  List<Integer> grades;

    public Student(String name, int age, int id, List<Integer> grades) {
        super(name, age, id);
        this.grades = grades;
    }
}
