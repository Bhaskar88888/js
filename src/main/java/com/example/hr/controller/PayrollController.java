package com.example.hr.controller;

import com.example.hr.model.Payslip;
import com.example.hr.service.PayrollService;
import org.springframework.web.bind.annotation.*;

import java.time.YearMonth;
import java.util.List;

@RestController
@RequestMapping("/api/payroll")
public class PayrollController {
    private final PayrollService payrollService;

    public PayrollController(PayrollService payrollService) {
        this.payrollService = payrollService;
    }

    @PostMapping("/run/{userId}")
    public Payslip run(@PathVariable Long userId, @RequestParam String month) {
        return payrollService.runForUser(userId, YearMonth.parse(month));
    }

    @GetMapping("/user/{userId}")
    public List<Payslip> byUser(@PathVariable Long userId) {
        return payrollService.byUser(userId);
    }
}
