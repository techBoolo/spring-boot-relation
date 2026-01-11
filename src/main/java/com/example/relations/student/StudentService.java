package com.example.relations.student;

import com.example.relations.student.dto.StudentRequestDto;
import com.example.relations.student.dto.StudentResponseDto;
import com.example.relations.student.entity.Student;
import com.example.relations.student.mapper.StudentMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    public StudentService(StudentRepository studentRepository, StudentMapper studentMapper) {
        this.studentRepository = studentRepository;
        this.studentMapper = studentMapper;
    }

    Student findById(Long id){
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("record not found."));
    }

    public StudentResponseDto create(StudentRequestDto studentRequestDto){
        Student student = studentMapper.toEntity(studentRequestDto);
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
