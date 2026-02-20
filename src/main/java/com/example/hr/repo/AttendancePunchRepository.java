package com.example.hr.repo;

import com.example.hr.model.AttendancePunch;
import com.example.hr.model.PunchType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.Instant;
import java.util.List;

public interface AttendancePunchRepository extends JpaRepository<AttendancePunch, Long> {
    List<AttendancePunch> findByUserIdOrderByServerTimestampDesc(Long userId);
    boolean existsByUserIdAndPunchTypeAndServerTimestampBetween(Long userId, PunchType punchType, Instant start, Instant end);
}
