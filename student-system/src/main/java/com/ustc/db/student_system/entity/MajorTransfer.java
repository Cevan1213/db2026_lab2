package com.ustc.db.student_system.entity;
import jakarta.persistence.*;

@Entity @Table(name = "major_transfer")
public class MajorTransfer {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String studentId;
    
    @ManyToOne @JoinColumn(name = "old_major_id") private Major oldMajor;
    @ManyToOne @JoinColumn(name = "new_major_id") private Major newMajor;
    
    private String newClassName; 
    private String applyDate;    
    private String status;       

    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getStudentId() { return studentId; } public void setStudentId(String studentId) { this.studentId = studentId; }
    public Major getOldMajor() { return oldMajor; } public void setOldMajor(Major oldMajor) { this.oldMajor = oldMajor; }
    public Major getNewMajor() { return newMajor; } public void setNewMajor(Major newMajor) { this.newMajor = newMajor; }
    public String getNewClassName() { return newClassName; } public void setNewClassName(String newClassName) { this.newClassName = newClassName; }
    public String getApplyDate() { return applyDate; } public void setApplyDate(String applyDate) { this.applyDate = applyDate; }
    public String getStatus() { return status; } public void setStatus(String status) { this.status = status; }
}