package com.backend.jobportal.company.controller;

import com.backend.jobportal.dto.CompanyDto;
import com.backend.jobportal.company.service.ICompanyService;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/companies")
@RequiredArgsConstructor
public class CompanyController {
    private final ICompanyService companyService;

    @GetMapping(path = "/public")
    public ResponseEntity<List<CompanyDto>> getAll() {
        List<CompanyDto> companies = companyService.getAllCompanies();
        return ResponseEntity.ok(companies);
    }

    @PostMapping(value = "/admin")
    public ResponseEntity<String> createCompany(@RequestBody @Valid CompanyDto companyDto) {
        boolean isCreated = companyService.createCompany(companyDto);
        if (isCreated) {
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body("Request processed successfully");
        } else {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Request processing failed");
        }
    }

    @GetMapping(path = "/admin")
    public ResponseEntity<List<CompanyDto>> getAllCompaniesForAdmin() {
        List<CompanyDto> companies = companyService.getAllCompaniesForAdmin();
        return ResponseEntity.ok(companies);
    }

    @DeleteMapping("/{id}/admin")
    public ResponseEntity<String> deleteCompanyForAdmin(@PathVariable @NotBlank String id) {
        companyService.deleteCompanyForAdmin(Long.valueOf(id));
        return ResponseEntity.ok().body("Company record deleted successfully");
    }

    @PutMapping("/{id}/admin")
    public ResponseEntity<String> updateCompanyForAdmin(@PathVariable @NotBlank String id, @RequestBody CompanyDto company) {

        boolean isUpdated = companyService.updateCompanyForAdmin(Long.valueOf(id), company);
        if (isUpdated) {
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body("Request processed successfully");
        } else {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Request processing failed");
        }
    }

}
