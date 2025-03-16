package com.example.jpa.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class CourseSpringDataJpaCommandLineRunner implements CommandLineRunner {

    @Autowired
    private CourseSpringDataJpaRepository courseSpringDataJpaRepository;

    @Override
    public void run(String... args) throws Exception {
        System.out.println("CourseSpringDataJpaCommandLineRunner.run()");

        courseSpringDataJpaRepository.save(new Course(1L, "AWS", "Ranga Karanam"));
        courseSpringDataJpaRepository.save(new Course(2L, "Azure", "Ranga Karanam"));
        courseSpringDataJpaRepository.save(new Course(3L, "GCP", "Ranga Karanam"));

        courseSpringDataJpaRepository.deleteById(2L);

        courseSpringDataJpaRepository.findById(1L);

        courseSpringDataJpaRepository.findAll().forEach(System.out::println);
        courseSpringDataJpaRepository.count();

        courseSpringDataJpaRepository.findByAuthor("Ranga Karanam").forEach(System.out::println);
        courseSpringDataJpaRepository.findByName("AWS").forEach(System.out::println);
    }
}
