package com.auth_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PatientController {
    @GetMapping("/patient/dashboard")
    public String patientDashboard() {
        return "Welcome Patient — secure endpoint";
    }
}
