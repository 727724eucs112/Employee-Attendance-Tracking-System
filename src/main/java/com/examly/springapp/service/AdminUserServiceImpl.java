package com.examly.springapp.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import com.examly.springapp.repository.AdminUserRepository;
import com.examly.springapp.model.AdminUser;

@Service
public class AdminUserServiceImpl implements AdminUserService {

    @Autowired
    private AdminUserRepository repository;

    public AdminUser create(AdminUser admin) {
        return repository.save(admin);
    }

    public AdminUser getById(Long id) {
        return repository.findById(id).orElseThrow();
    }

    public List<AdminUser> getAll() {
        return repository.findAll();
    }
}
