package com.ustc.db.student_system.entity;
import jakarta.persistence.*;

@Entity @Table(name = "course")
public class Course {
    @Id private String courseId;
    private String courseName;
    private Double credits;      
    private String semester;     
    private Integer hours;       
    private String prerequisite; 

    // 核心改造：开课单位指向专业
    @ManyToOne @JoinColumn(name = "major_id")
    private Major major;

    public String getCourseId() { return courseId; } public void setCourseId(String courseId) { this.courseId = courseId; }
    public String getCourseName() { return courseName; } public void setCourseName(String courseName) { this.courseName = courseName; }
    public Double getCredits() { return credits; } public void setCredits(Double credits) { this.credits = credits; }
    public String getSemester() { return semester; } public void setSemester(String semester) { this.semester = semester; }
    public Integer getHours() { return hours; } public void setHours(Integer hours) { this.hours = hours; }
    public String getPrerequisite() { return prerequisite; } public void setPrerequisite(String prerequisite) { this.prerequisite = prerequisite; }
    public Major getMajor() { return major; } public void setMajor(Major major) { this.major = major; }
}