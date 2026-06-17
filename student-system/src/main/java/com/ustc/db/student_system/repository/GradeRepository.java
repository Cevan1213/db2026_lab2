package com.ustc.db.student_system.repository;

import com.ustc.db.student_system.entity.Grade;
import com.ustc.db.student_system.entity.GradeId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;

@Repository
public interface GradeRepository extends JpaRepository<Grade, GradeId> {
    
    List<Grade> findByStudentId(String studentId);
    List<Grade> findByCourseId(String courseId);
    void deleteByStudentId(String studentId); 

    // 调用自定义函数：计算总学分
    @Query(value = "SELECT get_total_credits(:studentId)", nativeQuery = true)
    Double nativeGetTotalCredits(@Param("studentId") String studentId);

    // 调用存储过程：生成教务报表
    @Query(value = "CALL generate_course_report(:courseId)", nativeQuery = true)
    List<Map<String, Object>> nativeGetCourseReport(@Param("courseId") String courseId);
}