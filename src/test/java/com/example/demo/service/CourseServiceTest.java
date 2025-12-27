package com.example.demo.service;

import com.example.demo.dto.request.CourseRequestDto;
import com.example.demo.dto.response.CourseResponseDto;
import com.example.demo.entity.Course;
import com.example.demo.mapper.CourseMapper;
import com.example.demo.repository.CourseRepository;
import com.example.demo.service.impl.CourseServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.assertj.core.api.AssertionsForInterfaceTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CourseServiceTest {

    @Mock
    private CourseRepository courseRepository;

    @Mock
    private CourseMapper courseMapper;

    @InjectMocks
    private CourseServiceImpl courseService;

    @Test
    void getAllCourses_shouldReturnList() {
        Course course = new Course();
        course.setId(1L);
        course.setTitle("English A1");

        CourseResponseDto dto = new CourseResponseDto();
        dto.setId(1L);
        dto.setTitle("English A1");

        when(courseRepository.findAll()).thenReturn(List.of(course));
        when(courseMapper.toDto(course)).thenReturn(dto);

        List<CourseResponseDto> result = courseService.getAll();

        assertThat(result).hasSize(1);
    }
}
