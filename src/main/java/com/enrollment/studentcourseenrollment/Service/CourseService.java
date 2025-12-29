package com.enrollment.studentcourseenrollment.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.enrollment.studentcourseenrollment.model.Course;
import com.enrollment.studentcourseenrollment.repository.CourseRepository;

@Service
public class CourseService {

    @Autowired
    private CourseRepository courseRepository;

    //create course
    public Course createCourse(Course course){
     return courseRepository.save(course);
    }

    //get all course
    public List<Course> getAllCourse(){
        return courseRepository.findAll();
    }

    //get course by id
    public Course getCourseById(int id){
        return courseRepository.findById(id).
        orElseThrow(()-> new RuntimeException(" course does not exist"));
    }
     // delete course
     public void deleteCourse(int id){
        courseRepository.deleteById(id);
     }

}
