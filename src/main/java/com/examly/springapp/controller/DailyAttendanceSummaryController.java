package com.examly.springapp.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.time.LocalDate;
import org.springframework.data.domain.Page;
import com.examly.springapp.model.DailyAttendanceSummary;
import com.examly.springapp.service.DailyAttendanceSummaryService;

@RestController
@RequestMapping("/daily-summary")
public class DailyAttendanceSummaryController {

    @Autowired
    private DailyAttendanceSummaryService service;

    @PostMapping
    public DailyAttendanceSummary create(@RequestBody DailyAttendanceSummary summary) {
        return service.create(summary);
    }

    @GetMapping("/employee/{code}")
    public Page<DailyAttendanceSummary> getByEmployee(
            @PathVariable String code,
            @RequestParam LocalDate start,
            @RequestParam LocalDate end,
            @RequestParam int page,
            @RequestParam int size) {

        return service.getByEmployeeCode(code, start, end, page, size);
    }
}
