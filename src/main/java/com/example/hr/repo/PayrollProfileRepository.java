package com.example.hr.repo;

import com.example.hr.model.PayrollProfile;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PayrollProfileRepository extends JpaRepository<PayrollProfile, Long> {
    Optional<PayrollProfile> findByUserId(Long userId);
}
