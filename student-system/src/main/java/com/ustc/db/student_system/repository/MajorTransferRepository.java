package com.ustc.db.student_system.repository;
import com.ustc.db.student_system.entity.MajorTransfer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MajorTransferRepository extends JpaRepository<MajorTransfer, Long> {
    List<MajorTransfer> findByStudentId(String studentId);
    void deleteByStudentId(String studentId); // 供事务级联删除使用
}