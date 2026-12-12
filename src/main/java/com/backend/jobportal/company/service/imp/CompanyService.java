package com.backend.jobportal.company.service.imp;

import com.backend.jobportal.dto.CompanyDto;
import com.backend.jobportal.entity.Company;
import com.backend.jobportal.repository.CompanyRepository;
import com.backend.jobportal.company.service.ICompanyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CompanyService implements ICompanyService {
    private final CompanyRepository companyRepository;

    @Override
    public List<CompanyDto> getAll() {

        return companyRepository.findAll().stream().map(this::transformToDto).toList();
    }
    private CompanyDto transformToDto(Company company) {
        return new CompanyDto(
                company.getId(),
                company.getName(),
                company.getLogo(),
                company.getIndustry(),
                company.getSize(),
                company.getRating(),
                company.getLocations(),
                company.getFounded(),
                company.getDescription(),
                company.getEmployees(),
                company.getWebsite(),
                company.getCreatedAt());
    }
}
