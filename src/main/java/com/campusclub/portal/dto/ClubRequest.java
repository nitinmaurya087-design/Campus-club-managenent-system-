package com.campusclub.portal.dto;

import jakarta.validation.constraints.*;

public record ClubRequest(
    @NotBlank @Size(max = 120) String clubName,
    @NotBlank @Size(max = 60) String category,
    @NotBlank @Size(max = 120) String facultyCoordinator,
    @NotNull @Positive Integer maximumMembers,
    @NotBlank @Size(max = 1000) String description) {}
