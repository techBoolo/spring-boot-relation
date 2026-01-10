package com.example.relations.course.dto;

import jakarta.validation.constraints.NotBlank;

public record CourseRequestDto(

        @NotBlank
        String name,

        Long teacherId
) {
}
