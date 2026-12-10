package com.easybytes.jobportal.company.service.imp;

import com.easybytes.jobportal.company.dto.CompanyDto;
import com.easybytes.jobportal.company.entity.Company;
import com.easybytes.jobportal.company.repository.CompanyRepository;
import com.easybytes.jobportal.company.service.ICompanyService;
import lombok.NoArgsConstructor;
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
