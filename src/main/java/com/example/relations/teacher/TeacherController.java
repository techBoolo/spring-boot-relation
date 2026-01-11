package com.example.relations.teacher;

import com.example.relations.teacher.dto.TeacherRequestDto;
import com.example.relations.teacher.dto.TeacherResponseDto;
import com.example.relations.teacher.dto.TeacherUpdateDto;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/teachers")
public class TeacherController {

    private final TeacherService teacherService;

    public TeacherController(TeacherService teacherService) {
        this.teacherService = teacherService;
    }

    @PostMapping
    public TeacherResponseDto create(@Valid @RequestBody TeacherRequestDto teacherRequestDto){
        return teacherService.create(teacherRequestDto);
    }

    @GetMapping
    public List<TeacherResponseDto> getTeachers(){
        return teacherService.getTeachers();
    }

    @GetMapping("/{id}")
    public TeacherResponseDto getTeacher(@PathVariable Long id){
        return teacherService.getTeacher(id);
    }

    @PutMapping("/{id}")
    public TeacherResponseDto update(@PathVariable Long id, @RequestBody TeacherUpdateDto teacherUpdateDto){
        return teacherService.update(id, teacherUpdateDto);
    }

    @PatchMapping("/{id}")
    public TeacherResponseDto partialUpdate(@PathVariable Long id, @RequestBody TeacherUpdateDto teacherUpdateDtoDto){
        return teacherService.partialUpdate(id, teacherUpdateDtoDto);
    }

    @PatchMapping("/{id}/remove-courses")
    public TeacherResponseDto removeCourses(@PathVariable Long id, @RequestBody TeacherUpdateDto teacherUpdateDto){
        return teacherService.removeCourses(id, teacherUpdateDto);
    }
}
