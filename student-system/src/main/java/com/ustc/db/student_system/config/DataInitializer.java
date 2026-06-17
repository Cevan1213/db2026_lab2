package com.ustc.db.student_system.config;
import com.ustc.db.student_system.entity.College;
import com.ustc.db.student_system.entity.Major;
import com.ustc.db.student_system.repository.CollegeRepository;
import com.ustc.db.student_system.repository.MajorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class DataInitializer implements CommandLineRunner {
    @Autowired private CollegeRepository collegeRepo;
    @Autowired private MajorRepository majorRepo;

    @Override
    public void run(String... args) {
        if (collegeRepo.count() == 0) {
            College c1 = new College(); c1.setCollegeId("C01"); c1.setCollegeName("计算机科学与技术学院");
            College c2 = new College(); c2.setCollegeId("C02"); c2.setCollegeName("物理学院");
            College c3 = new College(); c3.setCollegeId("C03"); c3.setCollegeName("少年班学院");
            collegeRepo.saveAll(List.of(c1, c2, c3));

            Major m1 = new Major(); m1.setMajorId("M01"); m1.setMajorName("软件工程"); m1.setCollege(c1);
            Major m2 = new Major(); m2.setMajorId("M02"); m2.setMajorName("信息安全"); m2.setCollege(c1);
            Major m3 = new Major(); m3.setMajorId("M03"); m3.setMajorName("应用物理学"); m3.setCollege(c2);
            Major m4 = new Major(); m4.setMajorId("M04"); m4.setMajorName("交叉学科"); m4.setCollege(c3);
            majorRepo.saveAll(List.of(m1, m2, m3, m4));
        }
    }
}