package com.example.relations.student.dto;

import com.example.relations.address.dto.AddressRequestDto;

public record StudentRequestDto(
        String name,
        String email,
        AddressRequestDto address
) {
}
