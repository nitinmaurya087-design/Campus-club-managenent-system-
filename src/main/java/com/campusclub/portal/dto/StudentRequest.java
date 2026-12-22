package com.campusclub.portal.dto;

import jakarta.validation.constraints.*;

public record StudentRequest(
    @NotBlank @Size(max = 120) String studentName,
    @NotBlank @Email @Size(max = 180) String email,
    @Size(min = 6, max = 100) String password,
    @NotBlank @Size(max = 120) String course,
    @NotBlank @Pattern(regexp = "Year [1-6]", message = "Year must be between Year 1 and Year 6") String yearOfStudy) {}
