package com.example.relations.course.dto;

import com.example.relations.teacher.dto.TeacherRequestDto;

public record CourseRequestDto(

        String name,
        TeacherRequestDto teacher
) {
}
