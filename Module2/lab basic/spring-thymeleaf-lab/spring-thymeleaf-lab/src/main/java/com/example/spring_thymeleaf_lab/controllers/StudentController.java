package com.example.spring_thymeleaf_lab.controllers;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.spring_thymeleaf_lab.models.Student;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/students")
public class StudentController {

    private static final List<Student> students = new ArrayList<>();

    @GetMapping("/list")
    public String listStudents(@RequestParam(name = "keyword", required = false) String keyword, Model model) {
        List<Student> searchResults = students;
        if (keyword != null && !keyword.isEmpty()) {
            searchResults = students.stream()
                    .filter(s -> s.getName().toLowerCase().contains(keyword.toLowerCase()))
                    .collect(Collectors.toList());
        }
        model.addAttribute("students", searchResults);
        return "students/list";
    }

    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("student", new Student());
        return "students/register";
    }

    @PostMapping("/register")
    public String registerStudent(@Valid @ModelAttribute("student") Student student, BindingResult result) {
        if (result.hasErrors()) return "students/register";
        students.add(student);
        return "redirect:/students/list";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") int id, Model model) {
        if (id >= 0 && id < students.size()) {
            model.addAttribute("student", students.get(id));
            model.addAttribute("studentId", id);
            return "students/edit";
        }
        return "redirect:/students/list";
    }

    @PostMapping("/update/{id}")
    public String updateStudent(@PathVariable("id") int id, @Valid @ModelAttribute("student") Student student, BindingResult result, Model model) {
        if (result.hasErrors()) {
            model.addAttribute("studentId", id);
            return "students/edit";
        }
        students.set(id, student);
        return "redirect:/students/list";
    }

    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable("id") int id) {
        if (id >= 0 && id < students.size()) {
            students.remove(id);
        }
        return "redirect:/students/list";
    }

    @GetMapping("/dashboard")
    public String showDashboard(Model model) {
        Map<String, Long> stats = students.stream()
                .collect(Collectors.groupingBy(Student::getMajor, Collectors.counting()));
        model.addAttribute("stats", stats);
        model.addAttribute("total", students.size());
        return "students/dashboard";
    }
}