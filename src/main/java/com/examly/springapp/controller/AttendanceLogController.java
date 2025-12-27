package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import com.examly.springapp.model.AttendanceLog;
import com.examly.springapp.service.AttendanceLogService;

@RestController
@RequestMapping("/attendancelogs")
public class AttendanceLogController {

    @Autowired
    private AttendanceLogService service;

    @PostMapping
    public AttendanceLog create(@RequestBody AttendanceLog log) {
        return service.create(log);
    }

    @PutMapping("/{id}")
    public AttendanceLog update(
            @PathVariable Long id,
            @RequestBody AttendanceLog log) {
        return service.update(id, log);
    }

    @GetMapping
    public List<AttendanceLog> getAll() {
        return service.getAll();
    }
}
