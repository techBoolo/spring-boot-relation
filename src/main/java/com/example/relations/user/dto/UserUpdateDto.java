package com.example.relations.user.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.*;

import java.util.Set;

public record UserUpdateDto(

        @Pattern(regexp = ".*\\S.*", message = "Name cannot be empty")
        String name,

        @JsonFormat(with = JsonFormat.Feature.ACCEPT_SINGLE_VALUE_AS_ARRAY)
        @Size(min = 1, message = "At least one email is required")
        Set<@Email(message = "Invalid email format")
        @NotBlank(message = "Email cannot be blank") String> emails
) {
}
