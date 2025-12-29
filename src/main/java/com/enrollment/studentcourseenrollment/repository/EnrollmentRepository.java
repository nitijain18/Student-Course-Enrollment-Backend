package com.enrollment.studentcourseenrollment.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.enrollment.studentcourseenrollment.model.Enrollment;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Integer>{

}
