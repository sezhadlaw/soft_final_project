package com.example.demo.service;

import com.example.demo.dto.request.LessonRequestDto;
import com.example.demo.dto.response.LessonResponseDto;

import java.util.List;

public interface LessonService {

    LessonResponseDto create(LessonRequestDto dto);

    List<LessonResponseDto> getByCourse(Long courseId);

    void delete(Long id);
}

