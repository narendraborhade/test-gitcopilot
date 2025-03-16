package com.example.jpa.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class CourseJdbcRepositiry {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void insertCourse(Course course) {
        jdbcTemplate.update("insert into course (id, name, author) values(?,  ?, ?)",
                 course.getId(), course.getName(), course.getAuthor());
    }

    public void deleteCourseById(long id) {
        jdbcTemplate.execute("delete from course where id=" + id);
    }

    public void updateCourse() {
        jdbcTemplate.execute("update course set name='Spring Boot Updated' where id=10001");
    }

    public void selectCourseById(long id) {
        //jdbcTemplate.execute("select * from course where id=" + id);
        jdbcTemplate.queryForObject("select * from course where id=?", new Object[] { id }, (rs, rowNum) -> {
            System.out.println(rs.getLong("id") + " " + rs.getString("name") + " " + rs.getString("author"));
            return null;
        });
    }


}
