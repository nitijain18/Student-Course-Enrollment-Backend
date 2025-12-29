package com.enrollment.studentcourseenrollment.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.enrollment.studentcourseenrollment.model.Course;

public interface CourseRepository extends JpaRepository<Course, Integer>{

}
