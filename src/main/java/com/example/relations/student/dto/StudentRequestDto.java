package com.example.relations.student.dto;

import jakarta.validation.constraints.NotBlank;

import java.util.Set;

public record StudentRequestDto(

        @NotBlank
        String name,

        Set<Long> courseIds
) {
}
