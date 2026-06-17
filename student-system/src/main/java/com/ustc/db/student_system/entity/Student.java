package com.ustc.db.student_system.entity;
import jakarta.persistence.*;

@Entity @Table(name = "student")
public class Student {
    @Id private String studentId;
    private String name;
    private String gender;
    private String politicalStatus; 
    private String birthDate;       
    private String nativePlace;     
    private String ethnicity;       
    private String idCard;          
    private String sourcePlace;     
    private String phone;           
    private String className;       
    private String currentGrade;    
    private Integer schoolingLength;
    private String enrollmentDate;  
    private String isGraduated;     
    private String graduationDate;  
    private String avatarPath;      

    // 核心改造：指向专业实体的外键
    @ManyToOne @JoinColumn(name = "major_id")
    private Major major;

    public String getStudentId() { return studentId; } public void setStudentId(String studentId) { this.studentId = studentId; }
    public String getName() { return name; } public void setName(String name) { this.name = name; }
    public String getGender() { return gender; } public void setGender(String gender) { this.gender = gender; }
    public String getPoliticalStatus() { return politicalStatus; } public void setPoliticalStatus(String politicalStatus) { this.politicalStatus = politicalStatus; }
    public String getBirthDate() { return birthDate; } public void setBirthDate(String birthDate) { this.birthDate = birthDate; }
    public String getNativePlace() { return nativePlace; } public void setNativePlace(String nativePlace) { this.nativePlace = nativePlace; }
    public String getEthnicity() { return ethnicity; } public void setEthnicity(String ethnicity) { this.ethnicity = ethnicity; }
    public String getIdCard() { return idCard; } public void setIdCard(String idCard) { this.idCard = idCard; }
    public String getSourcePlace() { return sourcePlace; } public void setSourcePlace(String sourcePlace) { this.sourcePlace = sourcePlace; }
    public String getPhone() { return phone; } public void setPhone(String phone) { this.phone = phone; }
    public String getClassName() { return className; } public void setClassName(String className) { this.className = className; }
    public String getCurrentGrade() { return currentGrade; } public void setCurrentGrade(String currentGrade) { this.currentGrade = currentGrade; }
    public Integer getSchoolingLength() { return schoolingLength; } public void setSchoolingLength(Integer schoolingLength) { this.schoolingLength = schoolingLength; }
    public String getEnrollmentDate() { return enrollmentDate; } public void setEnrollmentDate(String enrollmentDate) { this.enrollmentDate = enrollmentDate; }
    public String getIsGraduated() { return isGraduated; } public void setIsGraduated(String isGraduated) { this.isGraduated = isGraduated; }
    public String getGraduationDate() { return graduationDate; } public void setGraduationDate(String graduationDate) { this.graduationDate = graduationDate; }
    public String getAvatarPath() { return avatarPath; } public void setAvatarPath(String avatarPath) { this.avatarPath = avatarPath; }
    public Major getMajor() { return major; } public void setMajor(Major major) { this.major = major; }
}