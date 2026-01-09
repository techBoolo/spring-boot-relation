package com.example.relations.student.mapper;

import com.example.relations.address.Address;
import com.example.relations.address.mapper.AddressMapper;
import com.example.relations.student.Student;
import com.example.relations.student.dto.StudentRequestDto;
import com.example.relations.student.dto.StudentResponseDto;
import com.example.relations.student.dto.StudentUpdateDto;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = "spring", uses = AddressMapper.class)
public interface StudentMapper {

    @Mapping(target = "id", ignore = true)
    Student toEntity(StudentRequestDto studentRequestDto);

    StudentResponseDto toDto(Student student);

    List<StudentResponseDto> toDtoList(List<Student> students);

    @Mapping(target = "id", ignore = true)
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateEntityFromDto(StudentUpdateDto studentUpdateDto, @MappingTarget Student student);
}
