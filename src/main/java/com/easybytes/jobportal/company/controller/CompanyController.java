package com.easybytes.jobportal.company.controller;

import com.easybytes.jobportal.company.dto.CompanyDto;
import com.easybytes.jobportal.company.entity.Company;
import com.easybytes.jobportal.company.service.ICompanyService;
import lombok.RequiredArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.function.EntityResponse;

import java.util.List;

@RestController
@RequestMapping("/companies")
@RequiredArgsConstructor 
public class CompanyController {
    private final ICompanyService companyService;

    @GetMapping
    public ResponseEntity<List<CompanyDto>> getAll() {
        List<CompanyDto> companies = companyService.getAll();
        return ResponseEntity.ok(companies);
    }

}
