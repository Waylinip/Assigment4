package org.example.assigment4.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.List;

@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@Data
public class Teacher extends Person {
    private List<String> subjects;

    public Teacher(String name, int age, int id, List<String> subjects) {
        super(name, age, id);
        this.subjects = subjects;
    }
}
