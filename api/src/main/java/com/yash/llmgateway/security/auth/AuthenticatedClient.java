package com.yash.llmgateway.security.auth;

import java.util.UUID;

public record AuthenticatedClient(
        UUID clientId,
        UUID organizationId,
        String clientName
) {
}
