package com.examly.springapp.controller;

import com.examly.springapp.model.AdminUser;
import com.examly.springapp.service.AdminUserService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminUserController {

    private final AdminUserService service;

    public AdminUserController(AdminUserService service) {
        this.service = service;
    }

    @PostMapping
    public AdminUser create(@RequestBody AdminUser admin) {
        return service.create(admin);
    }

    @GetMapping("/{id}")
    public AdminUser getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @GetMapping
    public List<AdminUser> getAll() {
        return service.getAll();
    }
}
