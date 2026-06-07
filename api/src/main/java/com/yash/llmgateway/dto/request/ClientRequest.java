package com.yash.llmgateway.dto.request;


import jakarta.validation.constraints.NotBlank;

import java.util.UUID;

public record ClientRequest(
        @NotBlank(message = "client id cannot be blank")
        UUID id
) {
}
