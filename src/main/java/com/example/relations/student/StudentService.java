package com.example.relations.student;

import com.example.relations.course.CourseRepository;
import com.example.relations.course.entity.Course;
import com.example.relations.student.dto.StudentRequestDto;
import com.example.relations.student.dto.StudentResponseDto;
import com.example.relations.student.entity.Student;
import com.example.relations.student.mapper.StudentMapper;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;
    private final CourseRepository courseRepository;

    public StudentService(StudentRepository studentRepository, StudentMapper studentMapper,
                          CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.studentMapper = studentMapper;
        this.courseRepository = courseRepository;
    }

    Student findById(Long id){
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("record not found."));
    }

    @Transactional
    public StudentResponseDto create(StudentRequestDto studentRequestDto){

        Set<Long> courseIds = studentRequestDto.courseIds();
        Student student = studentMapper.toEntity(studentRequestDto);
        if(courseIds != null){
            List<Course> courses = courseRepository.findAllById(courseIds);
            student.getCourses().addAll(courses);
        }

        Student savedStudent = studentRepository.save(student);
        return studentMapper.toDto(savedStudent);
    }

    public List<StudentResponseDto> getStudents(){
        List<Student> students = studentRepository.findAll();
        return studentMapper.toDtoList(students);
    }

    public StudentResponseDto getStudent(Long id){
        Student student = findById(id);
        return studentMapper.toDto(student);
    }
}
