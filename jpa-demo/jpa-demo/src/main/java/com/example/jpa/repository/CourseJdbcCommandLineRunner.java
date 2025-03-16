package com.example.jpa.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class CourseJdbcCommandLineRunner implements CommandLineRunner {

    @Autowired
    private CourseJdbcRepositiry courseJdbcRepositiry;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("CourseJdbcCommandLineRunner.run()");
        /*courseJdbcRepositiry.insertCourse(new Course(10001L, "Spring Boot in 100 Steps", "Ranga Karanam"));
        courseJdbcRepositiry.insertCourse(new Course(10002L, "Spring Boot in 100 Steps", "Ranga Karanam"));
        courseJdbcRepositiry.insertCourse(new Course(10003L, "Spring Boot in 100 Steps", "Ranga Karanam"));
        courseJdbcRepositiry.deleteCourseById(10002L);
        courseJdbcRepositiry.selectCourseById(10001L);*/

    }
}
