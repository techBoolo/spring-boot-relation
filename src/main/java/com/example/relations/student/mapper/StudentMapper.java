package com.example.relations.student.mapper;

import com.example.relations.address.Address;
import com.example.relations.address.mapper.AddressMapper;
import com.example.relations.student.Student;
import com.example.relations.student.dto.StudentRequestDto;
import com.example.relations.student.dto.StudentResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring", uses = AddressMapper.class)
public interface StudentMapper {

    @Mapping(target = "id", ignore = true)
    Student toEntity(StudentRequestDto studentRequestDto);

    StudentResponseDto toDto(Student student);

    List<StudentResponseDto> toDtoList(List<Student> students);
}
