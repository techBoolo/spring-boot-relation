package com.example.relations.student.dto;

import com.example.relations.address.dto.AddressResponseDto;

public record StudentResponseDto(
        Long id,
        String name,
        String email,
        AddressResponseDto address
) {
}
