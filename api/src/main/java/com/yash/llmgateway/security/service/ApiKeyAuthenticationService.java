package com.yash.llmgateway.security.service;

import com.yash.llmgateway.entity.Client;
import com.yash.llmgateway.exception.InvalidApiKeyException;
import com.yash.llmgateway.repository.ClientRepository;
import com.yash.llmgateway.security.auth.AuthenticatedClient;
import com.yash.llmgateway.util.security.HashUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ApiKeyAuthenticationService {

    private final ClientRepository clientRepository;

    private final HashUtil hashUtil;

    public AuthenticatedClient authenticate(String apiKey) {
        String apiKeyHash = hashUtil.sha256(apiKey);

        Client client = clientRepository.findByApiKeyHash(apiKeyHash)
                .orElseThrow(() -> new InvalidApiKeyException("Invalid API key"));

        return new AuthenticatedClient(
                client.getId(),
                client.getOrganization().getId(),
                client.getName()
        );

    }
}
