package com.example.demo.mapper;

import com.example.demo.dto.request.EnrollmentRequestDto;
import com.example.demo.dto.response.EnrollmentResponseDto;
import com.example.demo.entity.Enrollment;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface EnrollmentMapper {

    @Mapping(source = "userId", target = "student.id")
    @Mapping(source = "courseId", target = "course.id")
    Enrollment toEntity(EnrollmentRequestDto dto);

    @Mapping(source = "student.fullName", target = "studentName")
    @Mapping(source = "course.title", target = "courseTitle")
    EnrollmentResponseDto toDto(Enrollment enrollment);
}
