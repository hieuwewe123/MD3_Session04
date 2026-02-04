package org.example.session04.dto;

public class InstructorCreateRequest {

    private String name;
    private String email;

    // Constructor rỗng
    public InstructorCreateRequest() {
    }

    // Getters & Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
