package com.example.jpa.repository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Repository;

@Repository
@Transactional
public class CourseJpaRepository {

    @PersistenceContext
    private EntityManager entityManager;

    public void insertCourse(Course course) {
        entityManager.merge(course);
    }

    public void deleteCourseById(long id) {
        Course course = entityManager.find(Course.class, id);
        entityManager.remove(course);
    }

    public void updateCourse() {
        Course course = entityManager.find(Course.class, 10001L);
        course.setName("Spring Boot Updated");
        entityManager.merge(course);
    }

    public void selectCourseById(long id) {
        Course course = entityManager.find(Course.class, id);
        System.out.println(course);
    }
}
