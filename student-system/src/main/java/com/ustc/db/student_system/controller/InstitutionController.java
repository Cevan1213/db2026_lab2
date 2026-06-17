package com.ustc.db.student_system.controller;
import com.ustc.db.student_system.entity.College;
import com.ustc.db.student_system.entity.Major;
import com.ustc.db.student_system.repository.CollegeRepository;
import com.ustc.db.student_system.repository.MajorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/institutions")
@CrossOrigin
public class InstitutionController {
    @Autowired private CollegeRepository collegeRepository;
    @Autowired private MajorRepository majorRepository;

    @GetMapping("/colleges")
    public List<College> getAllColleges() { return collegeRepository.findAll(); }

    @GetMapping("/colleges/{collegeId}/majors")
    public List<Major> getMajorsByCollege(@PathVariable String collegeId) { return majorRepository.findByCollege_CollegeId(collegeId); }
}