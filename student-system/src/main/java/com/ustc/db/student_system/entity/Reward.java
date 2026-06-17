package com.ustc.db.student_system.entity;
import jakarta.persistence.*;

@Entity
@Table(name = "reward")
public class Reward {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String studentId;
    private String type;        // 奖惩类型 (如: 奖学金, 警告)
    private String description; // 详细说明
    private String recordDate;  // 记录日期

    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getStudentId() { return studentId; } public void setStudentId(String studentId) { this.studentId = studentId; }
    public String getType() { return type; } public void setType(String type) { this.type = type; }
    public String getDescription() { return description; } public void setDescription(String description) { this.description = description; }
    public String getRecordDate() { return recordDate; } public void setRecordDate(String recordDate) { this.recordDate = recordDate; }
}