package com.example.relations.student;

import com.example.relations.student.dto.StudentRequestDto;
import com.example.relations.student.dto.StudentResponseDto;
import com.example.relations.student.dto.StudentUpdateDto;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.nio.file.attribute.UserPrincipalLookupService;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @Transactional
    @PostMapping
    public StudentResponseDto create(@RequestBody StudentRequestDto studentRequestDto){
        return studentService.create(studentRequestDto);
    }

    @GetMapping
    public List<StudentResponseDto> getStudents(){
        return studentService.getStudents();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id){
        studentService.delete(id);
    }

    @GetMapping("/{id}")
    public StudentResponseDto getStudent(@PathVariable Long id){
        return studentService.getStudent(id);
    }

    @PatchMapping("/{id}")
    public StudentResponseDto update(
            @PathVariable Long id,
            @RequestBody StudentUpdateDto studentUpdateDto){
        return studentService.update(id, studentUpdateDto);
    }

    @GetMapping("/address/{id}")
    public StudentResponseDto studentByAddress(@PathVariable Long id){
       return studentService.studentByAddress(id);
    }
}
