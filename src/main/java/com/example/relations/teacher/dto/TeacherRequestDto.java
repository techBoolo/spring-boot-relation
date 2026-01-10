package com.example.relations.teacher.dto;

import com.example.relations.course.dto.CourseRequestDto;

import java.util.Set;

public record TeacherRequestDto(


        String name,
        Set<CourseRequestDto> course
) {
}
