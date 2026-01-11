package com.example.relations.student.dto;

import com.example.relations.course.dto.CourseResponseDto;

import java.util.Set;

public record StudentResponseDto(

        Long id,
        String name,
        Set<CourseResponseDto> courses
) {
}
