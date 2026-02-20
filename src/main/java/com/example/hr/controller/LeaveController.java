package com.example.hr.controller;

import com.example.hr.dto.LeaveApplyRequest;
import com.example.hr.model.LeaveRequest;
import com.example.hr.model.LeaveStatus;
import com.example.hr.service.LeaveService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leaves")
public class LeaveController {
    private final LeaveService leaveService;

    public LeaveController(LeaveService leaveService) {
        this.leaveService = leaveService;
    }

    @PostMapping
    public LeaveRequest apply(@Valid @RequestBody LeaveApplyRequest request) {
        return leaveService.apply(request);
    }

    @PatchMapping("/{leaveId}")
    public LeaveRequest review(@PathVariable Long leaveId, @RequestParam LeaveStatus status, @RequestParam(required = false) String remarks) {
        return leaveService.updateStatus(leaveId, status, remarks);
    }

    @GetMapping("/user/{userId}")
    public List<LeaveRequest> byUser(@PathVariable Long userId) {
        return leaveService.byUser(userId);
    }

    @GetMapping
    public List<LeaveRequest> all() {
        return leaveService.all();
    }
}
