package com.example.curdSpringBootDemo.controller;

import com.example.curdSpringBootDemo.entity.Student;
import com.example.curdSpringBootDemo.service.StudentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/students")
public class StudentController {

    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    //create student
    @PostMapping("/create")
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {
        Student createdStudent = studentService.createStudent(student);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(createdStudent);
    }

    //read student
//    @GetMapping("/get/{id}")
//    public ResponseEntity<Student> getStudent(@PathVariable Long id) {
//        Student studentResp = studentService.getStudent(id);
//        return ResponseEntity
//                .status(HttpStatus.OK)
//                .body(studentResp);
//    }

    //update student

    //delete student


}
