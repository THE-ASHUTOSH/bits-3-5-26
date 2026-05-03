package com.example.studentcourse.repository;

import com.example.studentcourse.entity.Course;
import com.example.studentcourse.entity.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE) // Assuming we don't want to replace with H2, or we could just use default H2. Let's rely on H2 for testing
class StudentRepositoryTest {

    @Autowired
    StudentRepository studentRepository;

    @Autowired
    CourseRepository courseRepository;

    @Test
    void testSaveStudent() {
        Student student = new Student();
        student.setName("John Doe");
        student.setEmail("john@example.com");

        Student saved = studentRepository.save(student);

        assertNotNull(saved.getStudentId());
    }

    @Test
    void testFindStudentsByCourseName() {
        Course course = new Course();
        course.setCourseName("Test Course");
        course = courseRepository.save(course);

        Student student = new Student();
        student.setName("Jane Doe");
        student.setCourses(Collections.singletonList(course));
        studentRepository.save(student);

        List<Student> students = studentRepository.findStudentsByCourseName("Test Course");

        assertEquals(1, students.size());
        assertEquals("Jane Doe", students.get(0).getName());
    }
}
