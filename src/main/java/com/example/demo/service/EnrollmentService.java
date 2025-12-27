package com.example.demo.service;

import com.example.demo.dto.request.EnrollmentRequestDto;
import com.example.demo.dto.response.EnrollmentResponseDto;

import java.util.List;

public interface EnrollmentService {

    EnrollmentResponseDto enroll(EnrollmentRequestDto dto);

    List<EnrollmentResponseDto> getUserEnrollments(Long userId);
}

