package com.examly.springapp.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;
import com.examly.springapp.repository.AttendanceLogRepository;
import com.examly.springapp.model.AttendanceLog;

@Service
public class AttendanceLogServiceImpl implements AttendanceLogService {

    @Autowired
    private AttendanceLogRepository repository;

    public AttendanceLog create(AttendanceLog log) {
        return repository.save(log);
    }

    public AttendanceLog update(Long id, AttendanceLog log) {
        AttendanceLog existing = repository.findById(id).orElseThrow();
        existing.setCheckOutTime(log.getCheckOutTime());
        existing.setStatus(log.getStatus());
        return repository.save(existing);
    }

    public List<AttendanceLog> getAll() {
        return repository.findAll();
    }
}
