package com.backend.jobportal.company.service;

import com.backend.jobportal.dto.CompanyDto;
import com.backend.jobportal.entity.Company;

import java.util.List;

public interface ICompanyService {

    List<CompanyDto> getAllCompanies();
    List<CompanyDto> getAllCompaniesForAdmin();
    boolean updateCompanyForAdmin(Long id,CompanyDto company);
    void deleteCompanyForAdmin(Long id);
    boolean createCompany(CompanyDto companyDto);
}
