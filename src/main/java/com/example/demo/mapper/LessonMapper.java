package com.example.demo.mapper;

import com.example.demo.dto.request.LessonRequestDto;
import com.example.demo.dto.response.LessonResponseDto;
import com.example.demo.entity.Lesson;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface LessonMapper {

    Lesson toEntity(LessonRequestDto dto);

    LessonResponseDto toDto(Lesson lesson);
}
