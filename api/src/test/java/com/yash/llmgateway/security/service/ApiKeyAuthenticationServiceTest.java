package com.yash.llmgateway.security.service;

import com.yash.llmgateway.entity.Client;
import com.yash.llmgateway.entity.Organization;
import com.yash.llmgateway.exception.InvalidApiKeyException;
import com.yash.llmgateway.repository.ClientRepository;
import com.yash.llmgateway.security.auth.AuthenticatedClient;
import com.yash.llmgateway.util.security.HashUtil;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ApiKeyAuthenticationServiceTest {

    @Mock
    private ClientRepository clientRepository;

    @Mock
    private HashUtil hashUtil;

    @InjectMocks
    private ApiKeyAuthenticationService service;

    @Test
    void shouldThrowWhenApiKeyInvalid() {

        String apiKey = "invalid-key";

        String hashedKey = "hashed-invalid-key";

        when(hashUtil.sha256(apiKey)).thenReturn(hashedKey);

        when(clientRepository.findByApiKeyHash(hashedKey)).thenReturn(Optional.empty());

        assertThrows(InvalidApiKeyException.class,
                () -> service.authenticate(apiKey)
        );
    }

    @Test
    void shouldAuthenticateClient() {

        UUID organizationId = UUID.randomUUID();

        UUID clientId = UUID.randomUUID();

        String apiKey = "lgw_live_test";

        String apiKeyHash = "hashed-key";

        Organization organization = Organization.builder()
                .id(organizationId)
                .name("Netflix")
                .build();

        Client client = Client.builder()
                .id(clientId)
                .name("Frontend")
                .apiKeyHash(apiKeyHash)
                .active(true)
                .organization(organization)
                .build();

        when(hashUtil.sha256(apiKey)).thenReturn(apiKeyHash);

        when(clientRepository.findByApiKeyHash(apiKeyHash)).thenReturn(Optional.of(client));

        AuthenticatedClient result = service.authenticate(apiKey);

        assertNotNull(result);

        assertEquals(clientId, result.clientId());

        assertEquals(organizationId, result.organizationId());

        assertEquals("Frontend", result.clientName());
    }

}
