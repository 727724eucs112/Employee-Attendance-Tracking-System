package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import com.examly.springapp.model.AttendanceRecord;
import com.examly.springapp.service.AttendanceRecordService;

@RestController
@RequestMapping("/attendance-records")
public class AttendanceRecordController {

    @Autowired
    private AttendanceRecordService service;

    @PostMapping
    public AttendanceRecord create(@RequestBody AttendanceRecord record) {
        return service.create(record);
    }

    @GetMapping
    public List<AttendanceRecord> getAll() {
        return service.getAll();
    }
}
