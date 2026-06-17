package com.ustc.db.student_system.entity;

import java.io.Serializable;
import java.util.Objects;

// 这个类不需要加 @Entity，它只是用来给 Grade 当主键的
public class GradeId implements Serializable {

    private String studentId;
    private String courseId;

    // 必须有无参构造函数
    public GradeId() {}

    public GradeId(String studentId, String courseId) {
        this.studentId = studentId;
        this.courseId = courseId;
    }

    // 联合主键类必须重写 equals 和 hashCode 方法（这是底层比对数据的硬性要求）
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        GradeId gradeId = (GradeId) o;
        return Objects.equals(studentId, gradeId.studentId) &&
               Objects.equals(courseId, gradeId.courseId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(studentId, courseId);
    }
}