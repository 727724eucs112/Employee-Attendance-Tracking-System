package com.examly.springapp.service;

import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;
import java.time.LocalDate;
import org.springframework.data.domain.*;
import com.examly.springapp.repository.DailyAttendanceSummaryRepository;
import com.examly.springapp.model.DailyAttendanceSummary;

@Service
public class DailyAttendanceSummaryServiceImpl
        implements DailyAttendanceSummaryService {

    @Autowired
    private DailyAttendanceSummaryRepository repository;

    public DailyAttendanceSummary create(DailyAttendanceSummary summary) {
        return repository.save(summary);
    }

    public Page<DailyAttendanceSummary> getByEmployeeCode(
            String code, LocalDate start, LocalDate end, int page, int size) {

        return repository.findByEmployeeCodeAndDateBetween(
                code, start, end, PageRequest.of(page, size));
    }
}
