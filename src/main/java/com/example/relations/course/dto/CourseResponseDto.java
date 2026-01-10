package com.example.relations.course.dto;

import com.example.relations.teacher.dto.TeacherResponseDto;

public record CourseResponseDto(
        Long id,
        TeacherResponseDto teacher
) {
}
