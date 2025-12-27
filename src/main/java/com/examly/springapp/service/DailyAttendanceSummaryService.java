package com.examly.springapp.service;

import java.time.LocalDate;
import org.springframework.data.domain.Page;
import com.examly.springapp.model.DailyAttendanceSummary;

public interface DailyAttendanceSummaryService {
    DailyAttendanceSummary create(DailyAttendanceSummary summary);
    Page<DailyAttendanceSummary> getByEmployeeCode(
            String code, LocalDate start, LocalDate end, int page, int size);
}
