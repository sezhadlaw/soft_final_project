package com.example.demo.mapper;

import com.example.demo.dto.request.CourseRequestDto;
import com.example.demo.dto.response.CourseResponseDto;
import com.example.demo.entity.Course;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CourseMapper {

    Course toEntity(CourseRequestDto dto);

    @Mapping(source = "teacher.fullName", target = "teacherName")
    CourseResponseDto toDto(Course course);
}

