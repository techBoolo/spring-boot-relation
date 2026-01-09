package com.example.relations.student;

import com.example.relations.exception.NotFoundException;
import com.example.relations.student.dto.StudentRequestDto;
import com.example.relations.student.dto.StudentResponseDto;
import com.example.relations.student.dto.StudentUpdateDto;
import com.example.relations.student.mapper.StudentMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;

    public StudentService(StudentRepository studentRepository, StudentMapper studentMapper) {
        this.studentRepository = studentRepository;
        this.studentMapper = studentMapper;
    }

    public Student findById(Long id){
        return studentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Record not found."));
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

    public void delete(Long id){
        if(studentRepository.existsById(id)){
            studentRepository.deleteById(id);
        } else {
            throw new NotFoundException("Nothing to delete.");
        }
    }

    public StudentResponseDto update(Long id, StudentUpdateDto studentUpdateDto){
        Student student = findById(id);
        studentMapper.updateEntityFromDto(studentUpdateDto, student);
        Student savedStudent = studentRepository.save(student);

        return studentMapper.toDto(savedStudent);
    }

    public StudentResponseDto studentByAddress(Long id){
       Student student = studentRepository.findByAddress(id)
                .orElseThrow(() -> new NotFoundException("Record not found with the given address"));
        return studentMapper.toDto(student);
    }
}
