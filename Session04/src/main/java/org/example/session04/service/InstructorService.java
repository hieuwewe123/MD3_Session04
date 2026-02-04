package org.example.session04.service;

import org.example.session04.dto.InstructorCreateRequest;
import org.example.session04.entity.Instructor;
import org.example.session04.repository.InstructorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class InstructorService {

    private final InstructorRepository instructorRepository;

    // Constructor Injection (khuyến nghị)
    public InstructorService(InstructorRepository instructorRepository) {
        this.instructorRepository = instructorRepository;
    }

    /**
     * Tìm instructor theo ID
     * @return Optional<Instructor> - khuyến khích sử dụng Optional để xử lý trường hợp không tìm thấy
     */
    public Optional<Instructor> findInstructorById(Long id) {
        return instructorRepository.findById(id);
    }

    /**
     * Tìm tất cả instructors
     */
    public List<Instructor> findAllInstructors() {
        return instructorRepository.findAll();
    }

    /**
     * Tạo mới một instructor từ request DTO
     * @return Instructor đã được lưu (có ID)
     */
    @Transactional
    public Instructor createInstructor(InstructorCreateRequest request) {
        // Tạo entity từ DTO
        Instructor instructor = new Instructor();
        instructor.setName(request.getName());
        instructor.setEmail(request.getEmail());

        // Lưu vào database → JPA sẽ tự sinh ID
        return instructorRepository.save(instructor);
    }

    // Phương thức bổ sung (tuỳ chọn - để xử lý trường hợp không tìm thấy)
    public Instructor getInstructorByIdOrThrow(Long id) {
        return instructorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Instructor not found with id: " + id));
    }

    // Xoá (tuỳ chọn)
    @Transactional
    public void deleteInstructor(Long id) {
        instructorRepository.deleteById(id);
    }
}
