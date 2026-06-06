package com.yash.llmgateway.dto.response;

import java.util.UUID;

public record CreateClientResponse(
        UUID id,
        String name,
        String apiKey
) {
}