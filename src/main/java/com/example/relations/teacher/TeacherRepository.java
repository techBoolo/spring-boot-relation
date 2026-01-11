package com.example.relations.teacher;

import com.example.relations.course.entity.Course;
import com.example.relations.teacher.entity.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Set;

@Repository
public interface TeacherRepository extends JpaRepository<Teacher, Long> {

    Teacher findByCourses(Set<Course> courses);
}
