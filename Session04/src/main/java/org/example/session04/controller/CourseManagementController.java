package org.example.session04.controller;

import org.example.session04.dto.*;
import org.example.session04.service.CourseService;
import org.example.session04.service.InstructorService;
import org.example.session04.service.StudentEnrollmentService;
import org.example.session04.service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class CourseManagementController {

    private final InstructorService instructorService;
    private final CourseService courseService;
    private final StudentService studentService;
    private final StudentEnrollmentService enrollmentService;

    public CourseManagementController(
            InstructorService instructorService,
            CourseService courseService,
            StudentService studentService,
            StudentEnrollmentService enrollmentService) {
        this.instructorService = instructorService;
        this.courseService = courseService;
        this.studentService = studentService;
        this.enrollmentService = enrollmentService;
    }

    // POST /api/instructors
    @PostMapping("/instructors")
    public ResponseEntity<ApiResponse<Void>> createInstructor(@RequestBody InstructorCreateRequest request) {
        instructorService.createInstructor(request);
        return ResponseEntity.ok(ApiResponse.success("Instructor created successfully"));
    }

    // POST /api/courses
    @PostMapping("/courses")
    public ResponseEntity<ApiResponse<Void>> createCourse(@RequestBody CourseCreateRequest request) {
        courseService.createCourse(request);
        return ResponseEntity.ok(ApiResponse.success("Course created successfully"));
    }

    // PUT /api/courses/{id}
    @PutMapping("/courses/{id}")
    public ResponseEntity<ApiResponse<Void>> updateCourse(
            @PathVariable Long id,
            @RequestBody CourseUpdateRequest request) {
        courseService.updateCourse(id, request);
        return ResponseEntity.ok(ApiResponse.success("Course updated successfully"));
    }

    // POST /api/students
    @PostMapping("/students")
    public ResponseEntity<ApiResponse<Void>> createStudent(@RequestBody StudentCreateRequest request) {
        studentService.createStudent(request);
        return ResponseEntity.ok(ApiResponse.success("Student created successfully"));
    }

    // POST /api/students-enrollments
    @PostMapping("/students-enrollments")
    public ResponseEntity<ApiResponse<Void>> enrollStudent(@RequestBody EnrollRequest request) {
        enrollmentService.enrollStudent(request.getStudentId(), request.getCourseId());
        return ResponseEntity.ok(ApiResponse.success("Student enrolled successfully"));
    }
}
