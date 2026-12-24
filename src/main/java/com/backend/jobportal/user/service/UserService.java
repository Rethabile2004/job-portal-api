package com.backend.jobportal.user.service;

import com.backend.jobportal.dto.UserDto;

import java.util.Optional;

public interface UserService {
    Optional<UserDto> searchUserByEmail(String email);
    UserDto assignCompanyToEmployer(Long userId, Long companyId);
    UserDto elevateToEmployer(Long id);
}
