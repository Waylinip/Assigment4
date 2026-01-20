package org.example.assigment4.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
public class Teacher extends Person {
    private List<String> subjects;

    public Teacher(String name, int age, int id, List<String> subjects) {
        super(name, age, id);
        this.subjects = subjects;
    }
}
