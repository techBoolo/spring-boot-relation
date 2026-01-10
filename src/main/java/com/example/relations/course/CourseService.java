package com.example.relations.course;

import com.example.relations.course.dto.CourseRequestDto;
import com.example.relations.course.dto.CourseResponseDto;
import com.example.relations.course.entity.Course;
import com.example.relations.course.mapper.CourseMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class CourseService {

    private final CourseMapper courseMapper;
    private final CourseRepository courseRepository;

    public CourseService(CourseMapper courseMapper, CourseRepository courseRepository) {
        this.courseMapper = courseMapper;
        this.courseRepository = courseRepository;
    }

    public CourseResponseDto create(CourseRequestDto courseRequestDto){
        Course course = courseMapper.toEntity(courseRequestDto);
        Course savedCourse = courseRepository.save(course);
        return courseMapper.toDto(savedCourse);
    }

    public List<CourseResponseDto> getCourses(){
        List<Course> courses = courseRepository.findAll();
        return courseMapper.toDtoList(courses);
    }

    public CourseResponseDto getCourse(Long id){
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Record not found"));

        return courseMapper.toDto(course);
    }
}
