package com.example.demo.service.impl;

import com.example.demo.dto.request.CourseRequestDto;
import com.example.demo.dto.response.CourseResponseDto;
import com.example.demo.entity.Course;
import com.example.demo.entity.User;
import com.example.demo.mapper.CourseMapper;
import com.example.demo.repository.CourseRepository;
import com.example.demo.repository.UserRepository;
import com.example.demo.service.CourseService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;
    private final CourseMapper courseMapper;
    private final UserRepository userRepository;

    @Override
    public CourseResponseDto create(CourseRequestDto dto) {

        Course course = courseMapper.toEntity(dto);

        if (dto.getTeacherId() != null) {
            User teacher = userRepository.findById(dto.getTeacherId())
                    .orElseThrow(() -> new RuntimeException("Teacher not found"));
            course.setTeacher(teacher);
        }

        return courseMapper.toDto(courseRepository.save(course));
    }

    @Override
    public CourseResponseDto getById(Long id) {
        return courseRepository.findById(id)
                .map(courseMapper::toDto)
                .orElseThrow(() -> new RuntimeException("Course not found"));
    }

    @Override
    public List<CourseResponseDto> getAll() {
        return courseRepository.findAll()
                .stream()
                .map(courseMapper::toDto)
                .toList();
    }

    @Override
    public void delete(Long id) {
        courseRepository.deleteById(id);
    }
}
