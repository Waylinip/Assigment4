package org.example.assigment4.controller;

import lombok.Getter;
import org.example.assigment4.model.Person;
import org.example.assigment4.model.Student;
import org.example.assigment4.model.Teacher;
import org.example.assigment4.service.PersonService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/persons")
public class PersonController {
    private final PersonService personService;
    public PersonController(PersonService personService) {
        this.personService = personService;
    }

    @GetMapping("/get/{id}")
    public Person getById(@PathVariable int id){
      return personService.getById(id);
    }
    @GetMapping("/getAllStudents")
    public List<Student> getAllStudents(){
        return personService.getStudents();
    }
    @GetMapping("/getAllTeachers")
    public List<Teacher> getAllTeachers(){
        return personService.getTeachers();
    }
    @PostMapping("/createStudent")
    public Student createStudent(@RequestBody Student student) {
        return personService.addStudent(student);
    }
    @PostMapping("/createTeacher")
    public Teacher createTeacher(@RequestBody Teacher teacher) {
        return personService.addTeacher(teacher);
    }
    @PutMapping("/students/{id}")
    public Student updateStudent(@RequestBody Student student, @PathVariable int id) {
        Student updated = personService.updateStudent(id, student);
        if (updated == null) {
           // return // exception
        }
        return updated;
    }
    @PutMapping("/teachers/{id}")
    public Teacher updateTeacher(@RequestBody Teacher teacher, @PathVariable int id) {
        Teacher updated = personService.updateTeacher(id, teacher);
        if (updated == null) {
           // return // exception
        }
        return updated;
    }
    @DeleteMapping("deleteStudent/{id}")
    public void deleteStudent(@PathVariable int id) {
        personService.deleteStudent(id);
    }
    @DeleteMapping("/deleteTeacher/{id}")
    public void deleteTeacher(@PathVariable int id) {
        personService.deleteTeacher(id);
    }
}
