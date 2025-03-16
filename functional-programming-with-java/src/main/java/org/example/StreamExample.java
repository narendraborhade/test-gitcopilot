package org.example;

import java.util.Arrays;
import java.util.List;

public class StreamExample {

    public static void main(String[] args) {
        System.out.println("Hello world!");

        List<String> courses = Arrays.asList("Spring", "Spring Boot", "API", "Microservices", "AWS", "PCF", "Azure", "Docker", "Kubernetes");

        System.out.println("All Course:" );
        courses.stream().forEach(System.out::println);

        System.out.println("Course Containing Spring:" );
        courses.stream().filter(course -> course.contains("Spring")).forEach(System.out::println);

        System.out.println("Course Containing 5 or more letters:" );
        courses.stream().filter(course -> course.length() >= 5).forEach(System.out::println);

        System.out.println("Course Containing 4 or more letters:" );
        courses.stream().filter(course -> course.length() >= 4).forEach(System.out::println);

        System.out.println("Course Containing 4 or more letters and Spring:" );
        courses.stream().filter(course -> course.length() >= 4).filter(course -> course.contains("Spring")).forEach(System.out::println);



    }
}
