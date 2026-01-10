package com.example.relations.teacher.mapper;

import com.example.relations.course.mapper.CourseMapper;
import com.example.relations.teacher.dto.TeacherRequestDto;
import com.example.relations.teacher.dto.TeacherResponseDto;
import com.example.relations.teacher.entity.Teacher;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring", uses = {CourseMapper.class})
public interface TeacherMapper {

    @Mapping(target = "id", ignore = true)
    Teacher toEntity(TeacherRequestDto teacherRequestDto);

    TeacherResponseDto toDto(Teacher teacher);

    List<TeacherResponseDto> toDtoList(List<Teacher> teachers);
}
