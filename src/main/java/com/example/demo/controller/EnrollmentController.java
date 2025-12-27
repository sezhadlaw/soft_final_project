package com.example.demo.controller;

import com.example.demo.dto.request.EnrollmentRequestDto;
import com.example.demo.dto.response.EnrollmentResponseDto;
import com.example.demo.service.EnrollmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/api/enrollments")
@RequiredArgsConstructor
@PreAuthorize("hasRole('USER')")
public class EnrollmentController {

    private final EnrollmentService enrollmentService;

    @PostMapping
    public EnrollmentResponseDto enroll(@RequestBody EnrollmentRequestDto dto) {
        return enrollmentService.enroll(dto);
    }

    @GetMapping("/user/{userId}")
    public List<EnrollmentResponseDto> getUserEnrollments(@PathVariable Long userId) {
        return enrollmentService.getUserEnrollments(userId);
    }
}
