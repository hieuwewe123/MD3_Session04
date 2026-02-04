package org.example.session04.service;

import org.example.session04.entity.Course;
import org.example.session04.entity.Student;
import org.example.session04.entity.StudentEnrollment;
import org.example.session04.repository.CourseRepository;
import org.example.session04.repository.StudentEnrollmentRepository;
import org.example.session04.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StudentEnrollmentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final StudentEnrollmentRepository enrollmentRepository;

    public StudentEnrollmentService(
            StudentRepository studentRepository,
            CourseRepository courseRepository,
            StudentEnrollmentRepository enrollmentRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    @Transactional
    public StudentEnrollment enrollStudent(Long studentId, Long courseId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + studentId)).getStudent();

        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + courseId));

        // Kiểm tra đã đăng ký chưa (tùy chọn nhưng rất khuyến khích)
        boolean alreadyEnrolled = enrollmentRepository.findAll().stream()
                .anyMatch(e -> e.getStudent().getId().equals(studentId) &&
                        e.getCourse().getId().equals(courseId));

        if (alreadyEnrolled) {
            throw new RuntimeException("Student has already enrolled in this course");
        }

        StudentEnrollment enrollment = new StudentEnrollment(student, course);
        return enrollmentRepository.save(enrollment);
    }
}