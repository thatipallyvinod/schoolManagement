package com.xSchool.service;

import com.xSchool.Entity.Admin;
import com.xSchool.controller.Teacher;
import com.xSchool.repository.AdminRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminServiceImpl implements AdminService {

    @Autowired
    private AdminRepository adminRepository;

	@Override
	public Admin registerAdmin(Admin admin) {
		
		return adminRepository.save(admin);
	}

	@Override
	public Admin findByEmailAndPassword(String email, String password) {
		
		return adminRepository.findByEmailAndPassword(email, password);
	}

  
    
    
}
