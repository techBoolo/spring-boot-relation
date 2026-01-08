package com.example.relations.user.dto;

import java.util.Set;

public record UserResponseDto(
        Long id,
        String name,
        Set<String> emails
) {
}
