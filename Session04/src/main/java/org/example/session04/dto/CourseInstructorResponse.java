package org.example.session04.dto;

public class CourseInstructorResponse {

    private Long id;
    private String name;

    // Constructor
    public CourseInstructorResponse(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    // Getters
    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}
