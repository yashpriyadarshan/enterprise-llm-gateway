package com.yash.llmgateway.dto.response;

import java.util.UUID;

public record ClientResponse(
        UUID id,
        String name,
        String apiKey
) {
}
