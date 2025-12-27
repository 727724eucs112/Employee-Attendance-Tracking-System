package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.AttendanceRecord;

public interface AttendanceRecordService {
    AttendanceRecord create(AttendanceRecord record);
    List<AttendanceRecord> getAll();
}
