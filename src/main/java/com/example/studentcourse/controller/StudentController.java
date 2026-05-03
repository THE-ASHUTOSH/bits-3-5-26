package com.example.studentcourse.controller;

import com.example.studentcourse.entity.Student;
import com.example.studentcourse.service.CourseService;
import com.example.studentcourse.service.StudentService;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;
    private final CourseService courseService;

    public StudentController(StudentService studentService, CourseService courseService) {
        this.studentService = studentService;
        this.courseService = courseService;
    }

    @GetMapping
    public String getAllStudents(Model model) {
        model.addAttribute("students", studentService.getAllStudents());
        return "student-list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("allCourses", courseService.getAllCourses());
        return "add-student";
    }

    @PostMapping("/save")
    public String saveStudent(@ModelAttribute Student student, Model model) {
        try {
            studentService.saveStudent(student);
            return "redirect:/students";
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("error", "Error saving student: " + e.getMessage());
            model.addAttribute("allCourses", courseService.getAllCourses());
            return "add-student";
        }
    }

    @GetMapping("/edit/{id}")
    public String editStudent(@PathVariable Long id, Model model) {
        model.addAttribute("student", studentService.getStudentById(id));
        model.addAttribute("allCourses", courseService.getAllCourses());
        return "edit-student";
    }

    @PostMapping("/update")
    public String updateStudent(@ModelAttribute Student student, Model model) {
        try {
            studentService.updateStudent(student.getStudentId(), student);
            return "redirect:/students";
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("error", "Error updating student: " + e.getMessage());
            model.addAttribute("allCourses", courseService.getAllCourses());
            return "edit-student";
        }
    }
    
    @GetMapping("/search")
    public String searchStudentsByCourse(@RequestParam(required = false) String courseName, Model model) {
        if (courseName != null && !courseName.isEmpty()) {
            model.addAttribute("students", studentService.getStudentsByCourseName(courseName));
        } else {
            model.addAttribute("students", studentService.getAllStudents());
        }
        return "student-list";
    }
}
