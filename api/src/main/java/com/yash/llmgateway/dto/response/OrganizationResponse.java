package com.yash.llmgateway.dto.response;

import java.util.UUID;

public record OrganizationResponse(

        UUID id,
        String name
) {
}