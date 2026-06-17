package com.ustc.db.student_system.controller;

import com.ustc.db.student_system.entity.Grade;
import com.ustc.db.student_system.repository.GradeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/grades")
@CrossOrigin
public class GradeController {

    @Autowired
    private GradeRepository gradeRepository;

    @PostMapping
    public Grade saveGrade(@RequestBody Grade grade) {
        return gradeRepository.save(grade);
    }

    @GetMapping("/student/{studentId}")
    public List<Grade> getGradesByStudent(@PathVariable String studentId) {
        return gradeRepository.findByStudentId(studentId);
    }

    @GetMapping("/course/{courseId}")
    public List<Grade> getGradesByCourse(@PathVariable String courseId) {
        return gradeRepository.findByCourseId(courseId);
    }

    // 获取学生总学分
    @GetMapping("/student/{studentId}/total-credits")
    public Double getTotalCredits(@PathVariable String studentId) {
        return gradeRepository.nativeGetTotalCredits(studentId);
    }

    // 获取单科报表
    @GetMapping("/course/{courseId}/report")
    public List<Map<String, Object>> getCourseReport(@PathVariable String courseId) {
        return gradeRepository.nativeGetCourseReport(courseId);
    }
}