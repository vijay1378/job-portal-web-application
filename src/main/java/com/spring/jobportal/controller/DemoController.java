package com.spring.jobportal.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {

    @GetMapping("/public/hello")
    public String publicEndpoint() {
        return "Hello, this is a PUBLIC endpoint!";
    }

    @GetMapping("/user/dashboard")
    public String userEndpoint() {
        return "Welcome USER! You are authenticated.";
    }

    @GetMapping("/admin/dashboard")
    public String adminEndpoint() {
        return "Welcome ADMIN! You have admin privileges.";
    }
}
