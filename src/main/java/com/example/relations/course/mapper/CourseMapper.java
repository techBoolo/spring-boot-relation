package com.example.relations.course.mapper;

import com.example.relations.course.dto.CourseRequestDto;
import com.example.relations.course.dto.CourseResponseDto;
import com.example.relations.course.entity.Course;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CourseMapper {

    Course toEntity(CourseRequestDto courseRequestDto);

    CourseResponseDto toDto(Course course);

    List<CourseResponseDto> toDtoList(List<Course> courses);
}
