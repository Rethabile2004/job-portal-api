package com.backend.jobportal.company.service;

import com.backend.jobportal.dto.CompanyDto;

import java.util.List;

public interface ICompanyService {
    List<CompanyDto> findAllWithJobsByStatus();
}
