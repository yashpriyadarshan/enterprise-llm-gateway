package com.yash.llmgateway.dto;

import java.util.UUID;

public record OrganizationResponse(

        UUID id,
        String name
) {
}
