package com.backend.jobportal.user.controller;

import com.backend.jobportal.dto.UserDto;
import com.backend.jobportal.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService service;

    @GetMapping("/search/admin")
    public ResponseEntity<?> searchUserByEmail(@RequestParam String email) {
        Optional<UserDto> userDto = service.searchUserByEmail(email);
        if (userDto.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("message", "User not found with email: " + email));
        }
        return ResponseEntity.ok(userDto.get());
    }

    @PostMapping("/{userId}/role/employer/admin")
    public ResponseEntity<?> elevateToEmployer(@PathVariable Long userId) {
        UserDto userDto = service.elevateToEmployer(userId);
        return ResponseEntity.ok(userDto);
    }

    @PostMapping("/{userId}/company/{companyId}/admin")
    public ResponseEntity<?> assignCompanyToEmployer(
            @PathVariable Long userId,
            @PathVariable Long companyId
    ){
        UserDto userDto = service.assignCompanyToEmployer(userId, companyId);
        return ResponseEntity.ok(userDto);
    }
}
