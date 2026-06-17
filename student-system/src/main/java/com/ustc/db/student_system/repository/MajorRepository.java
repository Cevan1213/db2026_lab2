package com.ustc.db.student_system.repository;
import com.ustc.db.student_system.entity.Major;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MajorRepository extends JpaRepository<Major, String> {
    // 自动生成的方法：根据学院ID查找该学院下的所有专业
    List<Major> findByCollege_CollegeId(String collegeId);
}