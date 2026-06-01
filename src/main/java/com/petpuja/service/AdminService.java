package com.petpuja.service;

import com.petpuja.model.Admin;
import com.petpuja.repository.AdminRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AdminService {

    @Autowired
    private AdminRepository adminRepository;

    public Admin saveAdmin(Admin admin) {

        return adminRepository.save(admin);
    }

    public List<Admin> getAllAdmins() {

        return adminRepository.findAll();
    }
}