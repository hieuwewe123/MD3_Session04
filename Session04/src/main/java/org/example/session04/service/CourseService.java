package org.example.session04.service;

import org.example.session04.dto.CourseCreateRequest;
import org.example.session04.dto.CourseInstructorResponse;
import org.example.session04.dto.CourseResponse;
import org.example.session04.dto.CourseUpdateRequest;
import org.example.session04.entity.Course;
import org.example.session04.entity.CourseStatus;
import org.example.session04.entity.Instructor;
import org.example.session04.repository.CourseRepository;
import org.example.session04.repository.InstructorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CourseService {

    private final CourseRepository courseRepository;
    private final InstructorRepository instructorRepository;

    public CourseService(CourseRepository courseRepository, InstructorRepository instructorRepository) {
        this.courseRepository = courseRepository;
        this.instructorRepository = instructorRepository;
    }

    @Transactional(readOnly = true)
    public List<CourseResponse> getAllCourses() {
        return courseRepository.findAll().stream()
                .map(this::toCourseResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public CourseResponse getCourseById(Long id) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + id));

        return toCourseResponse(course);
    }

    @Transactional
    public CourseResponse createCourse(CourseCreateRequest request) {
        if (request.getInstructorId() == null) {
            throw new IllegalArgumentException("Instructor ID is required");
        }

        Instructor instructor = instructorRepository.findById(request.getInstructorId())
                .orElseThrow(() -> new RuntimeException("Instructor not found with id: " + request.getInstructorId()));

        Course course = new Course();
        course.setTitle(request.getTitle());
        course.setStatus(request.getStatus() != null ? request.getStatus() : CourseStatus.DRAFT);
        course.setInstructor(instructor);

        Course saved = courseRepository.save(course);
        return toCourseResponse(saved);
    }

    @Transactional
    public CourseResponse updateCourse(Long id, CourseUpdateRequest request) {
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + id));

        // Chỉ cập nhật nếu có giá trị mới (partial update)
        if (request.getTitle() != null) {
            course.setTitle(request.getTitle());
        }
        if (request.getStatus() != null) {
            course.setStatus(request.getStatus());
        }
        if (request.getInstructorId() != null) {
            Instructor instructor = instructorRepository.findById(request.getInstructorId())
                    .orElseThrow(() -> new RuntimeException("Instructor not found with id: " + request.getInstructorId()));
            course.setInstructor(instructor);
        }

        Course updated = courseRepository.save(course);
        return toCourseResponse(updated);
    }

    // Phương thức helper để chuyển entity → DTO (giảm lặp code)
    private CourseResponse toCourseResponse(Course course) {
        return new CourseResponse(
                course.getId(),
                course.getTitle(),
                course.getStatus(),
                new CourseInstructorResponse(
                        course.getInstructor().getId(),
                        course.getInstructor().getName()
                )
        );
    }
}