package com.example.relations.course;

import com.example.relations.course.dto.CourseRequestDto;
import com.example.relations.course.dto.CourseResponseDto;
import com.example.relations.course.entity.Course;
import com.example.relations.course.mapper.CourseMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    private final CourseRepository courseRepository;
    private final CourseMapper courseMapper;

    public CourseService(CourseRepository courseRepository, CourseMapper courseMapper) {
        this.courseRepository = courseRepository;
        this.courseMapper = courseMapper;
    }

    Course findById(Long id){
        return courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("record not found"));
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
        Course course = findById(id);
        return courseMapper.toDto(course);
    }
}
