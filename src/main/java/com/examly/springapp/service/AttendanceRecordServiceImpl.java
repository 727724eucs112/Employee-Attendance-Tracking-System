package com.examly.springapp.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import com.examly.springapp.repository.AttendanceRecordRepository;
import com.examly.springapp.model.AttendanceRecord;

@Service
public class AttendanceRecordServiceImpl implements AttendanceRecordService {

    @Autowired
    private AttendanceRecordRepository repository;

    public AttendanceRecord create(AttendanceRecord record) {
        return repository.save(record);
    }

    public List<AttendanceRecord> getAll() {
        return repository.findAll();
    }
}
