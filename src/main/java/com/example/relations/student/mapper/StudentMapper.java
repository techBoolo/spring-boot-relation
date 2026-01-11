package com.example.relations.student.mapper;

import com.example.relations.course.entity.Course;
import com.example.relations.student.entity.Student;
import com.example.relations.student.dto.StudentRequestDto;
import com.example.relations.student.dto.StudentResponseDto;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface StudentMapper {

    @Mapping(target = "id", ignore = true)
    Student toEntity(StudentRequestDto studentRequestDto);

    StudentResponseDto toDto(Student student);

    List<StudentResponseDto> toDtoList(List<Student> students);
}
