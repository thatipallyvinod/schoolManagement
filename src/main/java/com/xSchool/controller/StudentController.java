package com.xSchool.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
@RequestMapping("/student")
public class StudentController {

	
	
	//work
    @GetMapping("/dashboard")
    public String studentDashboard() {
        return "user/dashboard"; // Thymeleaf template for student
    }
    
  //work
    @GetMapping("/fees")
    public String getstudentfees() {
        return "user/fee";
    }
    
  //work
    @GetMapping("/result")
    public String getStudentResult() {
        return "user/result";
    }
    
    
}