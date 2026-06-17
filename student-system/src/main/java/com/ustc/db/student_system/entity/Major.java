package com.ustc.db.student_system.entity;
import jakarta.persistence.*;

@Entity
@Table(name = "major")
public class Major {
    @Id private String majorId;
    private String majorName;
    
    @ManyToOne // 多对一关系：多个专业属于一个学院
    @JoinColumn(name = "college_id")
    private College college;

    public String getMajorId() { return majorId; } public void setMajorId(String majorId) { this.majorId = majorId; }
    public String getMajorName() { return majorName; } public void setMajorName(String majorName) { this.majorName = majorName; }
    public College getCollege() { return college; } public void setCollege(College college) { this.college = college; }
}