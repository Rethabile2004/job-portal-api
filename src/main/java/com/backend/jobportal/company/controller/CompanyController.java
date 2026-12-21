package com.backend.jobportal.company.controller;

import com.backend.jobportal.dto.CompanyDto;
import com.backend.jobportal.company.service.ICompanyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/companies")
@RequiredArgsConstructor 
public class CompanyController {
    private final ICompanyService companyService;

    @GetMapping(path="/public")
    public ResponseEntity<List<CompanyDto>> getAll() {
        List<CompanyDto> companies = companyService.findAllWithJobsByStatus();
        return ResponseEntity.ok(companies);
    }

}
