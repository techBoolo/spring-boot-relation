package com.example.relations.teacher.dto;

import com.example.relations.course.dto.CourseResponseDto;

import java.util.List;

public record TeacherResponseDto(
        Long id,
        String name,
        List<CourseResponseDto> courses
) {
}
