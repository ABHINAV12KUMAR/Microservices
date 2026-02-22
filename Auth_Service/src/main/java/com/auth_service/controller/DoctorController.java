package com.auth_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DoctorController {
    @GetMapping("/doctor/dashboard")
    public String doctorDashboard() {
        return "Welcome Doctor — secure endpoint";
    }
}
