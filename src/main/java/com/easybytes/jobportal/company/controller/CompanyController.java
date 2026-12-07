package com.easybytes.jobportal.company.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/companies")
public class CompanyController {
    @GetMapping(version = "1.0")
    public ResponseEntity<String> get() {
        return ResponseEntity.ok().body("Hello from version 1");
    }

    @GetMapping(version = "2.0")
    public ResponseEntity<String> get2() {
        return ResponseEntity.ok().body("Hello from version 2");
    }
}
