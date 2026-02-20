package com.example.hr.config;

import com.example.hr.model.*;
import com.example.hr.repo.LocationRepository;
import com.example.hr.repo.PayrollProfileRepository;
import com.example.hr.repo.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SeedData {
    @Bean
    CommandLineRunner load(UserRepository userRepository, LocationRepository locationRepository, PayrollProfileRepository payrollProfileRepository) {
        return args -> {
            if (userRepository.count() == 0) {
                User employee = new User();
                employee.setName("Demo Employee");
                employee.setEmail("employee@example.com");
                employee.setRole(Role.EMPLOYEE);
                employee.setDepartment("Engineering");
                employee = userRepository.save(employee);

                User manager = new User();
                manager.setName("Demo Manager");
                manager.setEmail("manager@example.com");
                manager.setRole(Role.MANAGER);
                manager.setDepartment("Engineering");
                userRepository.save(manager);

                User admin = new User();
                admin.setName("Demo Admin");
                admin.setEmail("admin@example.com");
                admin.setRole(Role.ADMIN);
                admin.setDepartment("HR");
                userRepository.save(admin);

                PayrollProfile profile = new PayrollProfile();
                profile.setUser(employee);
                profile.setBasicSalary(50000);
                profile.setAllowances(8000);
                profile.setDeductions(4000);
                payrollProfileRepository.save(profile);
            }

            if (locationRepository.count() == 0) {
                locationRepository.save(location("HQ A", "Central Office", 28.6139, 77.2090));
                locationRepository.save(location("Site B", "Project Site", 28.6125, 77.2015));
                locationRepository.save(location("Branch C", "South Branch", 28.6201, 77.2150));
            }
        };
    }

    private static Location location(String name, String address, double lat, double lon) {
        Location location = new Location();
        location.setName(name);
        location.setAddress(address);
        location.setLatitude(lat);
        location.setLongitude(lon);
        return location;
    }
}
