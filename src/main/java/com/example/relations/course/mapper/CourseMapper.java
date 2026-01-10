package com.example.relations.course.mapper;

import com.example.relations.course.dto.CourseDetailDto;
import com.example.relations.course.dto.CourseRequestDto;
import com.example.relations.course.dto.CourseResponseDto;
import com.example.relations.course.entity.Course;
import com.example.relations.teacher.mapper.TeacherMapper;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CourseMapper {

    @Mapping(target = "id", ignore = true)
    Course toEntity(CourseRequestDto courseRequestDto);

    CourseResponseDto toDto(Course course);

    CourseDetailDto toDetailDto(Course course);

    List<CourseDetailDto> toDetailDtoList(List<Course> courses);
}
