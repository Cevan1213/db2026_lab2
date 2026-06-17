package com.ustc.db.student_system.controller;

import com.ustc.db.student_system.entity.Course;
import com.ustc.db.student_system.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
@CrossOrigin // 允许前端跨域访问
public class CourseController {

    @Autowired
    private CourseRepository courseRepository;

    // 获取所有课程
    @GetMapping
    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    // 录入新课程
    @PostMapping
    public Course saveCourse(@RequestBody Course course) {
        return courseRepository.save(course);
    }
}