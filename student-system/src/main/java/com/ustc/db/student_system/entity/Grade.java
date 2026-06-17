package com.ustc.db.student_system.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;

@Entity
@Table(name = "grade")
@IdClass(GradeId.class) // 告诉系统，我的主键是由 GradeId 这个类定义的组合
public class Grade {

    @Id
    private String studentId; // 联合主键之一，也是关联学生表的外键
    
    @Id
    private String courseId;  // 联合主键之一，也是关联课程表的外键
    
    private Double score;     // 具体的考试分数

    // Getters 和 Setters
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    public String getCourseId() { return courseId; }
    public void setCourseId(String courseId) { this.courseId = courseId; }

    public Double getScore() { return score; }
    public void setScore(Double score) { this.score = score; }
}