package com.xSchool.service;



import com.xSchool.Entity.Admin;
import com.xSchool.controller.Teacher;

import java.util.List;

public interface AdminService {
    
	  Admin registerAdmin(Admin admin);
	  
	  Admin findByEmailAndPassword(String email, String password);
}
