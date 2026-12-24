package com.backend.jobportal.user.service.impl;

import com.backend.jobportal.constants.ApplicationConstants;
import com.backend.jobportal.dto.UserDto;
import com.backend.jobportal.entity.Company;
import com.backend.jobportal.entity.JobPortalUser;
import com.backend.jobportal.entity.Role;
import com.backend.jobportal.repository.CompanyRepository;
import com.backend.jobportal.repository.JobPortalUserRepository;
import com.backend.jobportal.repository.RoleRepository;
import com.backend.jobportal.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@Transactional(readOnly = true)
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final JobPortalUserRepository jobPortalUserRepository;
    private final RoleRepository roleRepository;
    private final CompanyRepository companyRepository;

    @Override
    public Optional<UserDto> searchUserByEmail(String email) {
        return  jobPortalUserRepository.findJobPortalUserByEmail(email).map(this::mapToUserDto);

    }

    @Transactional
    @Override
    public UserDto elevateToEmployer(Long id) {
        var user = jobPortalUserRepository.findById(id).orElseThrow(() -> new RuntimeException("Use not found with ID: " + id));
        // return the user if their role is of an employe
        if(ApplicationConstants.ROLE_EMPLOYER.equals(user.getRole().getName())) {
            return  mapToUserDto( user);
        }
        // check if the user is already an admin
        if (ApplicationConstants.ROLE_ADMIN.equals(user.getRole().getName())) {
            throw new RuntimeException("Cannot elevate an admin to employer");
        }

        Role role = roleRepository.findRoleByName(ApplicationConstants.ROLE_EMPLOYER).
                orElseThrow(() -> new RuntimeException("ROLE_EMPLOYER not found"));
        user.setRole(role);
        return mapToUserDto( user);
    }

    @Override
    public UserDto assignCompanyToEmployer(Long userId, Long companyId) {
        var user = jobPortalUserRepository.findById(userId).orElseThrow(() -> new RuntimeException("User not found with ID: " + userId));

        if(ApplicationConstants.ROLE_EMPLOYER.equals(user.getRole().getName())){
            throw new RuntimeException("User must be an employer to be assigned to a company");
        }

        Company company = companyRepository.findById(companyId).orElseThrow(() ->
                new RuntimeException("Company not found with ID: " + companyId));
        user.setCompany(company);
        return mapToUserDto(user);
    }

    private UserDto mapToUserDto(JobPortalUser user) {
        UserDto dto = new UserDto();
        BeanUtils.copyProperties(user, dto);
        dto.setUserId(user.getId());
        dto.setRole(user.getRole() != null ? user.getRole().getName() : null);
        dto.setCompanyId(user.getCompany() != null ? user.getCompany().getId() : null);
        dto.setCompanyName(user.getCompany() != null ? user.getCompany().getName() : null);
        return dto;
    }
}
