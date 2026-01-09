package com.example.relations.student.dto;

import com.example.relations.address.dto.AddressUpdateDto;

public record StudentUpdateDto(
        String name,
        String email,
        AddressUpdateDto address
) {
}
