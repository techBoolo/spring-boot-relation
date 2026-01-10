package com.example.relations.teacher;

import com.example.relations.teacher.dto.TeacherRequestDto;
import com.example.relations.teacher.dto.TeacherResponseDto;
import com.example.relations.teacher.entity.Teacher;
import com.example.relations.teacher.mapper.TeacherMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

@Service
public class TeacherService {

    private final TeacherRepository teacherRepository;
    private final TeacherMapper teacherMapper;

    public TeacherService(
            TeacherRepository teacherRepository,
            TeacherMapper teacherMapper) {
        this.teacherRepository = teacherRepository;
        this.teacherMapper = teacherMapper;
    }

    public TeacherResponseDto create(TeacherRequestDto teacherRequestDto){
        Teacher teacher = teacherMapper.toEntity(teacherRequestDto);
        Teacher savedTeacher = teacherRepository.save(teacher);
        return teacherMapper.toDto(savedTeacher);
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
}
