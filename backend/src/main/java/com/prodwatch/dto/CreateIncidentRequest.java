package com.prodwatch.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record CreateIncidentRequest(
    @NotBlank @Size(max=180) String title,
    @NotBlank @Size(max=80) String service,
    @Pattern(regexp="P[1-4]") String severity,
    @NotBlank @Size(max=2000) String description,
    @NotBlank @Size(max=100) String owner
) {}
