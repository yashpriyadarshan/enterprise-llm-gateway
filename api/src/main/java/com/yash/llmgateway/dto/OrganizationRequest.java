package com.yash.llmgateway.dto;

import jakarta.validation.constraints.NotBlank;

public record OrganizationRequest (

    @NotBlank(message = "Organization name is required")
    String name

) {
}