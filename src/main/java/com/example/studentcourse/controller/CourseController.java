package com.example.studentcourse.controller;

import com.example.studentcourse.entity.Course;
import com.example.studentcourse.service.CourseService;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public String getAllCourses(Model model) {
        model.addAttribute("courses", courseService.getAllCourses());
        return "course-list";
    }

    @GetMapping("/new")
    public String showCreateForm(Model model) {
        model.addAttribute("course", new Course());
        return "add-course";
    }

    @PostMapping("/save")
    public String saveCourse(@ModelAttribute Course course, Model model) {
        try {
            courseService.saveCourse(course);
            return "redirect:/courses";
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("error", "Error saving course: " + e.getMessage());
            return "add-course";
        }
    }

    @GetMapping("/edit/{id}")
    public String editCourse(@PathVariable Long id, Model model) {
        model.addAttribute("course", courseService.getCourseById(id));
        return "edit-course";
    }

    @PostMapping("/update")
    public String updateCourse(@ModelAttribute Course course, Model model) {
        try {
            courseService.updateCourse(course.getCourseId(), course);
            return "redirect:/courses";
        } catch (DataIntegrityViolationException e) {
            model.addAttribute("error", "Error updating course: " + e.getMessage());
            return "edit-course";
        }
    }
}
