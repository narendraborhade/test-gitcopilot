package com.nsbexample.springboot.spring_boot;


/*
{
    "id": 1,
    "name": "Java",
    "description": "Java Programming",
    "author": "Oracle"

}*/

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
public class CourseController {

    private Logger logger = LoggerFactory.getLogger(CourseController.class);

    @RequestMapping("/courses")
    public List<Course> retrieveCourses() {
        logger.trace("retrieveCourses called");
        logger.info("retrieveCourses called");
        return Arrays.asList(
                new Course(1, "Java", "Java Programming", "Oracle"),
                new Course(2, "Spring", "Spring Framework", "Pivotal"),
                new Course(3, "Spring Boot", "Spring Boot Framework", "Pivotal"),
                new Course(4, "Python", "Python Programming", "Python Software Foundation"),
                new Course(5, "Django", "Django Framework", "Django Software Foundation"),
                new Course(6, "Flask", "Flask Framework", "Pallets")
        );
    }
}
