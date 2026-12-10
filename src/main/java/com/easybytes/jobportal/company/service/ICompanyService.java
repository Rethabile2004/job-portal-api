package com.easybytes.jobportal.company.service;

import com.easybytes.jobportal.company.dto.CompanyDto;

import java.util.List;

public interface ICompanyService {
    List<CompanyDto> getAll();
}
