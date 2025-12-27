package com.example.demo.dto.request;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LessonRequestDto {
    private String title;
    private String content;
    private Long courseId;
}
