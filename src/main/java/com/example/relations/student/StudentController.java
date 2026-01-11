package com.example.relations.student;

import com.example.relations.student.dto.StudentRequestDto;
import com.example.relations.student.dto.StudentResponseDto;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public StudentResponseDto create(@RequestBody StudentRequestDto studentRequestDto){
        return studentService.create(studentRequestDto);
    }

    @GetMapping
    public List<StudentResponseDto> getStudents(){
        return studentService.getStudents();
    }

    @GetMapping("/{id}")
    public StudentResponseDto getStudent(@PathVariable Long id){
        return studentService.getStudent(id);
    }
}
