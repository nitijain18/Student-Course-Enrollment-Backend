package com.enrollment.studentcourseenrollment.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.enrollment.studentcourseenrollment.DTO.EnrollmentRequest;
import com.enrollment.studentcourseenrollment.Service.EnrollmentService;
import com.enrollment.studentcourseenrollment.model.Enrollment;

@RestController
public class EnrollmentController {
    @Autowired
    private EnrollmentService enrollmentService;
   
    @GetMapping("/enrollments")
    public List<Enrollment> getAllEnrollment() {
        return enrollmentService.getAllEnrollments();
    }
    @PostMapping ("/enroll")
    public Enrollment enrollStudent(@RequestBody EnrollmentRequest request){
    return enrollmentService.enrollStudent(request.getStudentId(),request.getCourseId());
    }
}
