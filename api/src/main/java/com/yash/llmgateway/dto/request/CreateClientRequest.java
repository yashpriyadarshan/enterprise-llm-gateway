package com.yash.llmgateway.dto.request;

import jakarta.validation.constraints.NotBlank;

public record CreateClientRequest(
        @NotBlank(message = "Client name is required")
        String name
) {
}
