package com.xSchool.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model; // ✅ correct
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.xSchool.Entity.Admin;
import com.xSchool.service.AdminService;
import org.springframework.web.bind.annotation.RequestBody;


@Controller
public class RegistrationController {

    @Autowired
    AdminService adminService;

    // Show registration form
    @GetMapping("/")
    public String showRegisterForm(Model model) {
        model.addAttribute("admin", new Admin()); // needed for form binding
        return "admin/register";
    }

    // Handle registration
    @PostMapping("/register")
    public String registerAdmin(@ModelAttribute Admin admin, Model model) {
        adminService.registerAdmin(admin); // save to H2 DB
        model.addAttribute("successMessage", "Admin registered successfully!");
        return "login"; // reload form page with success message
    }

    // Show login form
    @PostMapping("/login")
    public String loginAdmin(@ModelAttribute Admin admin, Model model) {
       
    	Admin existingAdmin = adminService.findByEmailAndPassword(admin.getEmail(),admin.getPassword());
        
    	if(existingAdmin!=null)
    	{
    		return "admin/dashboard";
    	}
    	else {
    		model.addAttribute("errorMessage","Admin not registered");
    		return "/";
    	}
      
    }
    
}
