package com.example.relations.address.mapper;

import com.example.relations.address.Address;
import com.example.relations.address.dto.AddressRequestDto;
import com.example.relations.address.dto.AddressResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AddressMapper {

    @Mapping(target = "id", ignore = true)
    Address toEntity(AddressRequestDto addressRequestDto);

    AddressResponseDto toDto(Address address);

    List<AddressResponseDto> toDtoList(List<Address> addresses);
}
