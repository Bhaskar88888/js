package com.example.hr.controller;

import com.example.hr.dto.PunchRequest;
import com.example.hr.model.AttendancePunch;
import com.example.hr.service.AttendanceService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {
    private final AttendanceService attendanceService;

    public AttendanceController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    @PostMapping("/punch")
    public ResponseEntity<AttendancePunch> punch(@Valid @RequestBody PunchRequest request, HttpServletRequest http) {
        return ResponseEntity.ok(attendanceService.punch(request, http.getRemoteAddr()));
    }

    @GetMapping("/{userId}")
    public List<AttendancePunch> byUser(@PathVariable Long userId) {
        return attendanceService.byUser(userId);
    }
}
