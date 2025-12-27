package com.example.demo.service;

import com.example.demo.dto.request.CourseRequestDto;
import com.example.demo.dto.response.CourseResponseDto;

import java.util.List;

public interface CourseService {

    CourseResponseDto create(CourseRequestDto dto);

    CourseResponseDto getById(Long id);

    List<CourseResponseDto> getAll();

    void delete(Long id);
}

