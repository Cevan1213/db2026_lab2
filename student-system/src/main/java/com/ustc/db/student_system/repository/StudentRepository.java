package com.ustc.db.student_system.repository;

import com.ustc.db.student_system.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, String> {
    // 继承 JpaRepository 后，自带 save(), findAll(), deleteById() 等方法
}