package com.enrollment.studentcourseenrollment.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.enrollment.studentcourseenrollment.model.Student;
import com.enrollment.studentcourseenrollment.repository.StudentRepository;

@Service
public class StudentService {

    @Autowired
  private StudentRepository studentRepository;

  //create student
  public Student createStudent(Student student){
    return studentRepository.save(student);
  }

  //get list of student
  public List<Student> getAllStudent(){
    return studentRepository.findAll();
  }

  // get student by id
  public Student getStudentById(int id){
    return studentRepository.findById(id).
    orElseThrow(()-> new RuntimeException("Student not found"));
  }
   
  public void deleteStudent(int id){
     studentRepository.deleteById(id);
  }

}
