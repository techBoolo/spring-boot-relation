package com.example.relations.course.dto;

public record CourseDetailDto(
        Long id,
        String name,
        TeacherInfoDto teacher
) {
}
