package com.example.studentcourse.config;

import com.example.studentcourse.entity.Course;
import com.example.studentcourse.entity.Student;
import com.example.studentcourse.repository.CourseRepository;
import com.example.studentcourse.repository.StudentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.Arrays;
import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner loadData(StudentRepository studentRepository, CourseRepository courseRepository) {
        return args -> {
            if (studentRepository.count() == 0 && courseRepository.count() == 0) {
                // Insert 10 Courses
                Course c1 = createCourse("Mathematics 101", "3 Months", "Prof. Smith");
                Course c2 = createCourse("Physics 201", "4 Months", "Dr. Johnson");
                Course c3 = createCourse("Chemistry 101", "3 Months", "Prof. Williams");
                Course c4 = createCourse("Biology 301", "5 Months", "Dr. Brown");
                Course c5 = createCourse("Computer Science 101", "6 Months", "Prof. Jones");
                Course c6 = createCourse("History 101", "3 Months", "Dr. Garcia");
                Course c7 = createCourse("Geography 201", "4 Months", "Prof. Miller");
                Course c8 = createCourse("Literature 101", "3 Months", "Dr. Davis");
                Course c9 = createCourse("Art 101", "2 Months", "Prof. Rodriguez");
                Course c10 = createCourse("Music 101", "2 Months", "Dr. Martinez");

                courseRepository.saveAll(Arrays.asList(c1, c2, c3, c4, c5, c6, c7, c8, c9, c10));

                // Insert 10 Students with assigned courses
                Student s1 = createStudent("Alice Cooper", "alice@example.com", "1234567890", "123 Main St", Arrays.asList(c1, c5));
                Student s2 = createStudent("Bob Dylan", "bob@example.com", "2345678901", "456 Oak Ave", Arrays.asList(c2, c3));
                Student s3 = createStudent("Charlie Parker", "charlie@example.com", "3456789012", "789 Pine Rd", Arrays.asList(c4, c5));
                Student s4 = createStudent("Diana Ross", "diana@example.com", "4567890123", "321 Elm St", Arrays.asList(c6, c8));
                Student s5 = createStudent("Elvis Presley", "elvis@example.com", "5678901234", "654 Maple Dr", Arrays.asList(c10));
                Student s6 = createStudent("Frank Sinatra", "frank@example.com", "6789012345", "987 Cedar Ln", Arrays.asList(c1, c7));
                Student s7 = createStudent("George Harrison", "george@example.com", "7890123456", "147 Birch Blvd", Arrays.asList(c9));
                Student s8 = createStudent("Harry Styles", "harry@example.com", "8901234567", "258 Walnut Ct", Arrays.asList(c2, c4, c6));
                Student s9 = createStudent("Iggy Pop", "iggy@example.com", "9012345678", "369 Cherry Way", Arrays.asList(c3, c8));
                Student s10 = createStudent("Jimi Hendrix", "jimi@example.com", "0123456789", "741 Spruce Pl", Arrays.asList(c5, c10));

                studentRepository.saveAll(Arrays.asList(s1, s2, s3, s4, s5, s6, s7, s8, s9, s10));
            }
        };
    }

    private Course createCourse(String name, String duration, String instructor) {
        Course course = new Course();
        course.setCourseName(name);
        course.setDuration(duration);
        course.setInstructorName(instructor);
        return course;
    }

    private Student createStudent(String name, String email, String phone, String address, List<Course> courses) {
        Student student = new Student();
        student.setName(name);
        student.setEmail(email);
        student.setPhoneNumber(phone);
        student.setAddress(address);
        student.setCourses(courses);
        return student;
    }
}
