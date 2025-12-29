package com.enrollment.studentcourseenrollment.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.enrollment.studentcourseenrollment.model.Student;

public interface StudentRepository extends JpaRepository<Student, Integer>{
    
}
