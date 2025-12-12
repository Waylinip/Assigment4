package org.example.assigment4.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@Data
public class Student extends Person {

    private List<Integer> grades;

    public Student(String name, int age, int id, List<Integer> grades) {
        super(name, age, id);
        this.grades = grades;
    }
}
