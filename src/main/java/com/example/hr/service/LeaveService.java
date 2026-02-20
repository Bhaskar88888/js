package com.example.hr.service;

import com.example.hr.dto.LeaveApplyRequest;
import com.example.hr.model.LeaveRequest;
import com.example.hr.model.LeaveStatus;
import com.example.hr.model.User;
import com.example.hr.repo.LeaveRequestRepository;
import com.example.hr.repo.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LeaveService {
    private final LeaveRequestRepository leaveRequestRepository;
    private final UserRepository userRepository;

    public LeaveService(LeaveRequestRepository leaveRequestRepository, UserRepository userRepository) {
        this.leaveRequestRepository = leaveRequestRepository;
        this.userRepository = userRepository;
    }

    public LeaveRequest apply(LeaveApplyRequest request) {
        User user = userRepository.findById(request.getUserId()).orElseThrow();
        LeaveRequest leave = new LeaveRequest();
        leave.setUser(user);
        leave.setLeaveType(request.getLeaveType());
        leave.setFromDate(request.getFromDate());
        leave.setToDate(request.getToDate());
        leave.setHalfDay(request.isHalfDay());
        leave.setReason(request.getReason());
        leave.setAttachmentUrl(request.getAttachmentUrl());
        leave.setStatus(LeaveStatus.PENDING);
        return leaveRequestRepository.save(leave);
    }

    public LeaveRequest updateStatus(Long leaveId, LeaveStatus status, String remarks) {
        LeaveRequest leave = leaveRequestRepository.findById(leaveId).orElseThrow();
        leave.setStatus(status);
        leave.setManagerRemarks(remarks);
        return leaveRequestRepository.save(leave);
    }

    public List<LeaveRequest> byUser(Long userId) {
        return leaveRequestRepository.findByUserIdOrderByIdDesc(userId);
    }

    public List<LeaveRequest> all() {
        return leaveRequestRepository.findAll();
    }
}
