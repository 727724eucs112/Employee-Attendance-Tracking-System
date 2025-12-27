package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.AdminUser;

public interface AdminUserService {
    AdminUser create(AdminUser admin);
    AdminUser getById(Long id);
    List<AdminUser> getAll();
}
