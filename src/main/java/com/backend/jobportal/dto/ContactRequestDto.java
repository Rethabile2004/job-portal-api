package com.backend.jobportal.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.io.Serializable;

public record ContactRequestDto(
        @NotBlank(message = "Email cannot be empty")
        @Email(message = "Invalid email address")
        String email,
        @NotBlank(message = "Message cannot be empty")
        @Size(min = 5, max = 500, message = "Message must be between 5 and 500 characters")
        String message,
        @NotBlank(message = "Name cannot be empty")
        @Size(min = 5, max = 30, message = "Name must between 5 and 30")
        String name,
        @NotBlank(message = "Subject cannot be empty")
        @Size(min = 5, max = 50, message = "Subject must be between 5 and 50")
        String subject,
        @NotBlank(message = "User type cannot be empty")
        @Pattern(regexp = "Job Seeker|Employer|Other", message = "User type must be one of: Job Seeker|Employer|Other")
        String userType
) implements Serializable {

}
