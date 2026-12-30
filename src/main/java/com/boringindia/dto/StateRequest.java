package com.boringindia.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record StateRequest(

        @NotBlank(message = "State name is required")
        @Size(max = 100, message = "State name must not exceed 100 characters")
        String name,

        @NotBlank(message = "State code is required")
        @Size(max = 20, message = "State code must not exceed 20 characters")
        String code,

        boolean unionTerritory
) {
}
