package com.example.demo.service.impl;

import com.example.demo.dto.request.EnrollmentRequestDto;
import com.example.demo.dto.response.EnrollmentResponseDto;
import com.example.demo.mapper.EnrollmentMapper;
import com.example.demo.repository.EnrollmentRepository;
import com.example.demo.service.EnrollmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EnrollmentServiceImpl implements EnrollmentService {

    private final EnrollmentRepository enrollmentRepository;
    private final EnrollmentMapper enrollmentMapper;

    @Override
    public EnrollmentResponseDto enroll(EnrollmentRequestDto dto) {
        return enrollmentMapper.toDto(
                enrollmentRepository.save(enrollmentMapper.toEntity(dto))
        );
    }

    @Override
    public List<EnrollmentResponseDto> getUserEnrollments(Long userId) {
        return enrollmentRepository.findByStudentId(userId)
                .stream()
                .map(enrollmentMapper::toDto)
                .toList();
    }
}

