package com.enrollment.studentcourseenrollment.Service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.enrollment.studentcourseenrollment.model.Course;
import com.enrollment.studentcourseenrollment.model.Enrollment;
import com.enrollment.studentcourseenrollment.model.Student;
import com.enrollment.studentcourseenrollment.repository.CourseRepository;
import com.enrollment.studentcourseenrollment.repository.EnrollmentRepository;
import com.enrollment.studentcourseenrollment.repository.StudentRepository;

@Service
public class EnrollmentService {

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private StudentRepository studentRepository;

    //enroll student in course
    public Enrollment enrollStudent(int studentId , int courseId){
        Student student = studentRepository.findById(studentId).
        orElseThrow(()->new RuntimeException("Student not found"));

        Course course = courseRepository.findById(courseId).
        orElseThrow(()->new RuntimeException("Course not found"));

        Enrollment enrollment = new Enrollment();
        enrollment.setStudent(student);
        enrollment.setCourse(course);
        enrollment.setEnrolledAt(LocalDateTime.now());
        return enrollmentRepository.save(enrollment);
    }

    //get all enrollment
    public List<Enrollment> getAllEnrollments(){
        return enrollmentRepository.findAll();
    }
}
