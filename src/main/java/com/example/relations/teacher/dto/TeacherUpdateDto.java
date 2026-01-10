package com.example.relations.teacher.dto;

import java.util.Set;

public record TeacherUpdateDto(
        String name,
        Set<Long> courseIds
) {
}
