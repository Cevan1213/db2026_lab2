package com.ustc.db.student_system.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "college")
public class College {
    @Id private String collegeId;
    private String collegeName;

    public String getCollegeId() { return collegeId; } public void setCollegeId(String collegeId) { this.collegeId = collegeId; }
    public String getCollegeName() { return collegeName; } public void setCollegeName(String collegeName) { this.collegeName = collegeName; }
}