package com.example.skillgap_finder.controller;

import com.example.skillgap_finder.service.GapReportService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/gapreport")
@RequiredArgsConstructor
public class GapReportController {

    private final GapReportService gapReportService;

    @GetMapping("/{employeeId}")
    public ResponseEntity<Map<String, Object>> getGapReport(@PathVariable Long employeeId) {
        Map<String, Object> report = gapReportService.generateReport(employeeId);
        if (report.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(report);
    }
}
