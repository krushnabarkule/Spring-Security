package com.springSecurity.course.springSecurity.Controller;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthCheckController {

    @GetMapping("/")
    public String healthCheck(HttpServletRequest request) {
        return "OK, Health Check Done " + request.getSession().getId();
    }
}
