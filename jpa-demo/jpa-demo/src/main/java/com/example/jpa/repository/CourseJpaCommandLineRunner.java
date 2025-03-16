package com.example.jpa.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class CourseJpaCommandLineRunner implements CommandLineRunner {

    @Autowired
    private CourseJpaRepository courseJpaRepository;

    @Override
    public void run(String... args) throws Exception {
        /*System.out.println("CourseJpaCommandLineRunner.run()");
        courseJpaRepository.insertCourse(new Course(10001L, "AWS", "Ranga Karanam"));
        courseJpaRepository.insertCourse(new Course(10002L, "Azure", "Ranga Karanam"));
        courseJpaRepository.insertCourse(new Course(10003L, "GCP", "Ranga Karanam"));

        courseJpaRepository.deleteCourseById(10002L);
        courseJpaRepository.selectCourseById(10001L);
*/
    }
}
