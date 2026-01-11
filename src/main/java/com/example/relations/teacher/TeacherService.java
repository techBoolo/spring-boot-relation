package com.example.relations.teacher;

import com.example.relations.course.CourseRepository;
import com.example.relations.course.entity.Course;
import com.example.relations.teacher.dto.TeacherRequestDto;
import com.example.relations.teacher.dto.TeacherResponseDto;
import com.example.relations.teacher.dto.TeacherUpdateDto;
import com.example.relations.teacher.entity.Teacher;
import com.example.relations.teacher.mapper.TeacherMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.Set;

@Service
public class TeacherService {

    private final TeacherRepository teacherRepository;
    private final TeacherMapper teacherMapper;
    private final CourseRepository courseRepository;

    public TeacherService(
            TeacherRepository teacherRepository,
            TeacherMapper teacherMapper,
            CourseRepository courseRepository) {
        this.teacherRepository = teacherRepository;
        this.teacherMapper = teacherMapper;
        this.courseRepository = courseRepository;
    }

    public Teacher findById(Long id){
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Record not found."));
        return teacher;
    }

    public TeacherResponseDto create(TeacherRequestDto teacherRequestDto){
        Teacher teacher = teacherMapper.toEntity(teacherRequestDto);
        Teacher savedTeacher = teacherRepository.save(teacher);

        Set<Long> courseIds = teacherRequestDto.courseIds();
        if(courseIds != null){
            List<Course> courses = courseRepository.findAllById(courseIds);
            for(Course course : courses){
                course.setTeacher(savedTeacher);
            }
            courseRepository.saveAll(courses);
        }
        Teacher tt = findById(savedTeacher.getId());
        return teacherMapper.toDto(tt);
    }

    public List<TeacherResponseDto> getTeachers(){
        List<Teacher> teachers = teacherRepository.findAll();
        return teacherMapper.toDtoList(teachers);
    }

    public TeacherResponseDto getTeacher(Long id){
        Teacher teacher = teacherRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Record not found."));
        return teacherMapper.toDto(teacher);
    }

    public TeacherResponseDto update(Long id, TeacherUpdateDto teacherUpdateDto){
        Teacher teacher = findById(id);
        teacherMapper.updateEntityFromDto(teacherUpdateDto, teacher);

        Set<Long> courseIds = teacherUpdateDto.courseIds();

        if(teacherUpdateDto.courseIds() != null) {
            List<Course> courses = courseRepository.findByTeacher(teacher);
            for(Course course : courses){
                course.setTeacher(null);
            }
            // we might required to save the courses here check

            List<Course> newCourses = courseRepository.findAllById(courseIds);
            for(Course course : newCourses){
                course.setTeacher(teacher);
            }

            courseRepository.saveAll(newCourses);
        }
        Teacher savedTeacher = teacherRepository.save(teacher);
        return teacherMapper.toDto(savedTeacher);
    }

    public TeacherResponseDto partialUpdate(Long id, TeacherUpdateDto teacherUpdateDto){
        Teacher teacher = findById(id);
        teacherMapper.updateEntityFromDto(teacherUpdateDto, teacher);

        Set<Long> courseIds = teacherUpdateDto.courseIds();
        if(courseIds != null) {
            List<Course> courses = courseRepository.findAllById(courseIds);
            for (Course course : courses) {
                course.setTeacher(teacher);
            }
            courseRepository.saveAll(courses);
        }
        Teacher savedTeacher = teacherRepository.save(teacher);
        return teacherMapper.toDto(savedTeacher);
    }

    public TeacherResponseDto removeCourses(Long id, TeacherUpdateDto teacherUpdateDto){

        Set<Long> courseIds = teacherUpdateDto.courseIds();
        if(courseIds != null){
            List<Course> courses = courseRepository.findAllById(courseIds);
            for (Course course : courses){
                course.setTeacher(null);
            }
            courseRepository.saveAll(courses);
        }
        Teacher teacher = findById(id);
        return teacherMapper.toDto(teacher);
    }
}
