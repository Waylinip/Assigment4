package org.example.assigment4.service;

import jakarta.annotation.PostConstruct;
import org.example.assigment4.model.Person;
import org.example.assigment4.model.Student;
import org.example.assigment4.model.Teacher;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class PersonService {
    private final Map<Integer, Student> students = new HashMap<>();
    private final Map<Integer, Teacher> teachers = new HashMap<>();

    private int nextStudentId = 1;
    private int nextTeacherId = 1;

    @PostConstruct
    public void init() {
        addStudent(new Student("Alice", 20, 0, List.of(90, 85, 95)));
        addStudent(new Student("Tom", 22, 0, List.of(70, 80, 75)));

        addTeacher(new Teacher("Bob", 45, 0, List.of("Math", "Physics")));
        addTeacher(new Teacher("Carol", 38, 0, List.of("History")));
    }

    public Person getById(int id) {
        Person p = students.get(id);
        if (p != null) return p;

        return teachers.get(id);
    }

    public List<Student> getStudents() {
        return new ArrayList<>(students.values());
    }

    public List<Teacher> getTeachers() {
        return new ArrayList<>(teachers.values());
    }

    public Student addStudent(Student student) {
        int id = nextStudentId++;
        student.setId(id);
        students.put(id, student);
        return student;
    }

    public Teacher addTeacher(Teacher teacher) {
        int id = nextTeacherId++;
        teacher.setId(id);
        teachers.put(id, teacher);
        return teacher;
    }

    public Teacher deleteTeacher(int id) {
        return teachers.remove(id);
    }

    public Student deleteStudent(int id) {
        return students.remove(id);
    }


    public Student updateStudent(int id, Student updatedStudent) {
        Student existing = students.get(id);
        if (existing == null) return null;

        existing.setAge(updatedStudent.getAge());
        existing.setGrades(updatedStudent.getGrades());

        return existing;
    }

//    public Student updateStudent(int id, String field, Object value) {
//        Student existing = students.get(id);
//        if (existing == null) return null;
//
//        switch (field.toLowerCase()) {
//            case "age" -> existing.setAge((Integer) value);
//            case "grades" -> existing.setGrades((List<Integer>) value);
//            default -> throw new IllegalArgumentException("Unknown field: " + field);
//        }
//
//        return existing;
//    }


    public Teacher updateTeacher(int id, Teacher updatedTeacher) {
        Teacher existing = teachers.get(id);
        if (existing == null) return null;

        existing.setAge(updatedTeacher.getAge());
        existing.setSubjects(updatedTeacher.getSubjects());

        return existing;
    }

}
