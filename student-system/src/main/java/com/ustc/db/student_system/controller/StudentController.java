package com.ustc.db.student_system.controller;

import com.ustc.db.student_system.entity.Student;
import com.ustc.db.student_system.entity.Reward;
import com.ustc.db.student_system.entity.MajorTransfer;
import com.ustc.db.student_system.repository.GradeRepository;
import com.ustc.db.student_system.repository.StudentRepository;
import com.ustc.db.student_system.repository.RewardRepository;
import com.ustc.db.student_system.repository.MajorTransferRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/students")
@CrossOrigin 
public class StudentController {

    @Autowired private StudentRepository studentRepository;
    @Autowired private GradeRepository gradeRepository;
    @Autowired private RewardRepository rewardRepository;
    @Autowired private MajorTransferRepository majorTransferRepository;

    @GetMapping
    public List<Student> getAllStudents() { return studentRepository.findAll(); }

    @PostMapping
    public Student saveStudent(@RequestBody Student student) { return studentRepository.save(student); }

    @DeleteMapping("/{id}")
    @Transactional 
    public String deleteStudentAndGrades(@PathVariable String id) {
        try {
            gradeRepository.deleteByStudentId(id); 
            rewardRepository.deleteByStudentId(id); 
            majorTransferRepository.deleteByStudentId(id); 
            studentRepository.deleteById(id);
            return "删除成功，事务已提交";
        } catch (Exception e) {
            throw new RuntimeException("删除失败，触发事务回滚", e);
        }
    }

    @PostMapping("/{id}/avatar")
    public String uploadAvatar(@PathVariable String id, @RequestParam("file") MultipartFile file) {
        try {
            String originalFilename = file.getOriginalFilename();
            String extension = originalFilename != null && originalFilename.contains(".") ? originalFilename.substring(originalFilename.lastIndexOf(".")) : ".jpg";
            String newFileName = id + "_" + UUID.randomUUID() + extension;
            String dirPath = System.getProperty("user.dir") + "/uploads/";
            File dir = new File(dirPath); if (!dir.exists()) dir.mkdirs(); 
            File dest = new File(dirPath + newFileName); file.transferTo(dest);
            Student student = studentRepository.findById(id).orElseThrow(() -> new RuntimeException("找不到该学生"));
            String avatarUrl = "http://localhost:8080/uploads/" + newFileName;
            student.setAvatarPath(avatarUrl);
            studentRepository.save(student);
            return "上传成功！图片地址：" + avatarUrl;
        } catch (IOException e) {
            throw new RuntimeException("上传头像失败", e);
        }
    }

    @GetMapping("/{id}/rewards")
    public List<Reward> getRewards(@PathVariable String id) { return rewardRepository.findByStudentId(id); }

    @PostMapping("/{id}/rewards")
    public Reward addReward(@PathVariable String id, @RequestBody Reward reward) {
        reward.setStudentId(id);
        return rewardRepository.save(reward);
    }

    @GetMapping("/{id}/transfers")
    public List<MajorTransfer> getTransfers(@PathVariable String id) { return majorTransferRepository.findByStudentId(id); }

    //外键关联下的转专业逻辑
    @PostMapping("/{id}/transfers")
    @Transactional
    public MajorTransfer addTransfer(@PathVariable String id, @RequestBody MajorTransfer transfer) {
        Student student = studentRepository.findById(id).orElseThrow(() -> new RuntimeException("找不到该学生"));
        
        // 记录旧专业（对象映射）
        transfer.setOldMajor(student.getMajor());
        
        // 为学生更新为新专业
        student.setMajor(transfer.getNewMajor());
        student.setClassName(transfer.getNewClassName());
        studentRepository.save(student);

        // 保存异动流水
        transfer.setStudentId(id);
        transfer.setStatus("审批通过(档案已同步)");
        return majorTransferRepository.save(transfer);
    }
}