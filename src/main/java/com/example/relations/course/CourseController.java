package com.example.relations.course;

import com.example.relations.course.dto.CourseRequestDto;
import com.example.relations.course.dto.CourseResponseDto;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {
    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @PostMapping
    public CourseResponseDto create(@RequestBody CourseRequestDto courseRequestDto){
        return courseService.create(courseRequestDto);
    }

    @GetMapping
    public List<CourseResponseDto> getCourses(){
        return courseService.getCourses();
    }

    @GetMapping("/{id}")
    public CourseResponseDto getCourse(@PathVariable Long id){
        return courseService.getCourse(id);
    }
}

