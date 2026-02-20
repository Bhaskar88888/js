package com.example.hr.service;

import com.example.hr.model.*;
import com.example.hr.repo.LeaveRequestRepository;
import com.example.hr.repo.PayrollProfileRepository;
import com.example.hr.repo.PayslipRepository;
import com.example.hr.repo.UserRepository;
import org.springframework.stereotype.Service;

import java.time.YearMonth;
import java.util.List;

@Service
public class PayrollService {
    private final UserRepository userRepository;
    private final PayrollProfileRepository payrollProfileRepository;
    private final LeaveRequestRepository leaveRequestRepository;
    private final PayslipRepository payslipRepository;

    public PayrollService(UserRepository userRepository, PayrollProfileRepository payrollProfileRepository, LeaveRequestRepository leaveRequestRepository, PayslipRepository payslipRepository) {
        this.userRepository = userRepository;
        this.payrollProfileRepository = payrollProfileRepository;
        this.leaveRequestRepository = leaveRequestRepository;
        this.payslipRepository = payslipRepository;
    }

    public Payslip runForUser(Long userId, YearMonth month) {
        User user = userRepository.findById(userId).orElseThrow();
        PayrollProfile profile = payrollProfileRepository.findByUserId(userId).orElseThrow();

        int daysInMonth = month.lengthOfMonth();
        int leaveDays = (int) leaveRequestRepository.findByUserIdOrderByIdDesc(userId).stream()
                .filter(l -> l.getStatus() == LeaveStatus.APPROVED)
                .filter(l -> YearMonth.from(l.getFromDate()).equals(month) || YearMonth.from(l.getToDate()).equals(month))
                .count();

        int presentDays = Math.max(daysInMonth - leaveDays - 2, 0);
        int absentDays = Math.max(daysInMonth - presentDays - leaveDays, 0);

        double gross = profile.getBasicSalary() + profile.getAllowances();
        double net = gross - profile.getDeductions();

        Payslip payslip = new Payslip();
        payslip.setUser(user);
        payslip.setPayMonth(month.toString());
        payslip.setGrossPay(gross);
        payslip.setDeductions(profile.getDeductions());
        payslip.setNetPay(net);
        payslip.setPresentDays(presentDays);
        payslip.setLeaveDays(leaveDays);
        payslip.setAbsentDays(absentDays);
        return payslipRepository.save(payslip);
    }

    public List<Payslip> byUser(Long userId) {
        return payslipRepository.findByUserIdOrderByPayMonthDesc(userId);
    }
}
