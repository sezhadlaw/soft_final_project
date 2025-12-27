package com.example.demo.service.impl;

import com.example.demo.dto.request.LessonRequestDto;
import com.example.demo.dto.response.LessonResponseDto;
import com.example.demo.entity.Course;
import com.example.demo.entity.Lesson;
import com.example.demo.mapper.LessonMapper;
import com.example.demo.repository.CourseRepository;
import com.example.demo.repository.LessonRepository;
import com.example.demo.service.LessonService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class LessonServiceImpl implements LessonService {

    private final LessonRepository lessonRepository;
    private final LessonMapper lessonMapper;
    private final CourseRepository courseRepository;

    @Override
    public LessonResponseDto create(LessonRequestDto dto) {

        Lesson lesson = lessonMapper.toEntity(dto);

        Course course = courseRepository.findById(dto.getCourseId())
                .orElseThrow(() -> new RuntimeException("Course not found"));

        lesson.setCourse(course);

        return lessonMapper.toDto(lessonRepository.save(lesson));
    }

    @Override
    public List<LessonResponseDto> getByCourse(Long courseId) {
        return lessonRepository.findByCourseId(courseId)
                .stream()
                .map(lessonMapper::toDto)
                .toList();
    }

    @Override
    public void delete(Long id) {
        lessonRepository.deleteById(id);
    }
}
