package com.example.relations.course;

import com.example.relations.course.dto.CourseDetailDto;
import com.example.relations.course.dto.CourseRequestDto;
import com.example.relations.course.dto.CourseResponseDto;
import com.example.relations.course.entity.Course;
import com.example.relations.course.mapper.CourseMapper;
import com.example.relations.teacher.TeacherRepository;
import com.example.relations.teacher.entity.Teacher;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
public class CourseService {

    private final CourseMapper courseMapper;
    private final CourseRepository courseRepository;
    private final TeacherRepository teacherRepository;

    public CourseService(CourseMapper courseMapper, CourseRepository courseRepository,
                         TeacherRepository teacherRepository) {
        this.courseMapper = courseMapper;
        this.courseRepository = courseRepository;
        this.teacherRepository = teacherRepository;
    }

    public CourseResponseDto create(CourseRequestDto courseRequestDto){

        Long teacherId = courseRequestDto.teacherId();

        Course course = courseMapper.toEntity(courseRequestDto);

        if(teacherId != null){
            Optional<Teacher> teacher = teacherRepository.findById(teacherId);
            teacher.ifPresent(course::setTeacher);
        }
        Course savedCourse = courseRepository.save(course);
        return courseMapper.toDto(savedCourse);
    }

    public List<CourseDetailDto> getCourses(){
        List<Course> courses = courseRepository.findAll();
        return courseMapper.toDetailDtoList(courses);
    }

    public CourseDetailDto getCourse(Long id){
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Record not found"));

        return courseMapper.toDetailDto(course);
    }
}
