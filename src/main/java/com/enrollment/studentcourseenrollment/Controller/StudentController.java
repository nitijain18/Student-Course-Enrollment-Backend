package com.enrollment.studentcourseenrollment.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.enrollment.studentcourseenrollment.Service.StudentService;
import com.enrollment.studentcourseenrollment.model.Student;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PostMapping;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    //get mapping 
    @GetMapping
    public List<Student> getAllStudent(){
        return studentService.getAllStudent();
    }
    //post mapping
    @PostMapping 
    public Student createStudent(@RequestBody Student student){
        return studentService.createStudent(student);
    }
    //get mapping by id
    @GetMapping("/{id}")
    public Student getStudent(@PathVariable int id){
         return studentService.getStudentById(id);
    }
    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable int id) {
        studentService.deleteStudent(id);
    }
}
