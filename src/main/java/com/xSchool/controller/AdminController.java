package com.xSchool.controller;

import com.xSchool.Entity.Admin;
import com.xSchool.service.AdminService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;



@Controller
@RequestMapping("/admin") 
public class AdminController {

    @Autowired
    private AdminService adminService;

   
    //work
    @GetMapping("/dashboard")
    public String defaultAdminPage() {
      
        return "admin/dashboard";
    }

    
    
    //work
    @GetMapping("/fees")
    public String adminfees() {
      
        return "admin/fees";
    }
    //work
    @GetMapping("/result")
    public String adminStudentResult() {
        return "admin/results";
    }
    
    //work
    @GetMapping("/manageStudents")
    public String manageStudents(Model model) {
       // List<Student> students = studentService.getAllStudents(); // fetch all students
       // model.addAttribute("students", students); // pass to template
        return "admin/students";
    }

    
    
    
    @GetMapping("/manageTeachers")
    public String getTeachers() {
        return "admin/manageTeachers";
    }
    
    @GetMapping("/teachers/add")
    public String addTeacher(Model model) {
        model.addAttribute("teacher", new Teacher()); // Provide empty teacher object
        return "admin/addTeacher";
    }

   

    
    
}
