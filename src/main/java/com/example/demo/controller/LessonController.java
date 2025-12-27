package com.example.demo.controller;

import com.example.demo.dto.request.LessonRequestDto;
import com.example.demo.dto.response.LessonResponseDto;
import com.example.demo.service.LessonService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/lessons")
@RequiredArgsConstructor
@PreAuthorize("hasAnyRole('ADMIN','TEACHER')")
public class LessonController {

    private final LessonService lessonService;

    @PostMapping
    public LessonResponseDto create(@RequestBody LessonRequestDto dto) {
        return lessonService.create(dto);
    }

    @GetMapping("/course/{courseId}")
    @PreAuthorize("isAuthenticated()")
    public List<LessonResponseDto> getByCourse(@PathVariable Long courseId) {
        return lessonService.getByCourse(courseId);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        lessonService.delete(id);
    }
}
