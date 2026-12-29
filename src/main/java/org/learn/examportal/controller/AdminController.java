package org.learn.examportal.controller;

import java.util.List;

import org.learn.examportal.model.Admin;
import org.learn.examportal.repository.AdminRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/v1/")
public class AdminController {
	private final AdminRepository adminRepository;

	public AdminController(AdminRepository adminRepository) {
		this.adminRepository = adminRepository;
	}
	
	@GetMapping("/admin")
	public List<Admin> getAllAdmin(){
		return adminRepository.findAll();
	}
}
