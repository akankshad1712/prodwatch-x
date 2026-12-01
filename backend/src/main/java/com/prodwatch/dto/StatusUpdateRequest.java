package com.prodwatch.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record StatusUpdateRequest(@NotBlank @Size(max=24) String status, @NotBlank @Size(max=500) String note) {}
