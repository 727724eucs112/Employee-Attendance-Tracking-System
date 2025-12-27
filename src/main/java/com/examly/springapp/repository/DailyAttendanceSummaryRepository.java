package com.examly.springapp.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.examly.springapp.model.DailyAttendanceSummary;
import java.time.LocalDate;
import org.springframework.data.domain.*;

public interface DailyAttendanceSummaryRepository
        extends JpaRepository<DailyAttendanceSummary, Long> {

    Page<DailyAttendanceSummary>
    findByEmployeeCodeAndDateBetween(
            String employeeCode,
            LocalDate start,
            LocalDate end,
            Pageable pageable);
}
