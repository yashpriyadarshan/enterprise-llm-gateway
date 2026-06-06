package com.yash.llmgateway.service;

import com.yash.llmgateway.dto.request.CreateClientRequest;
import com.yash.llmgateway.entity.Organization;
import com.yash.llmgateway.exception.ResourceAlreadyExistsException;
import com.yash.llmgateway.exception.ResourceNotFoundException;
import com.yash.llmgateway.mapper.ClientMapper;
import com.yash.llmgateway.repository.ClientRepository;
import com.yash.llmgateway.repository.OrganizationRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ClientServiceTest {

    @Mock
    private ClientRepository clientRepository;

    @Mock
    private ClientMapper clientMapper;

    @Mock
    private OrganizationRepository organizationRepository;

    @InjectMocks
    private ClientService clientService;

    @Test
    void shouldCreateClient() {

    }

    @Test
    void shouldThrowWhenClientAlreadyExist() {

        UUID organizationId = UUID.randomUUID();

        Organization organization = Organization.builder()
                .id(organizationId)
                .name("Netflix")
                .build();

        CreateClientRequest request = new CreateClientRequest("Frontend");

        when(organizationRepository.findById(organizationId)).thenReturn(Optional.of(organization));

        when(clientRepository.existsByNameAndOrganization_Id(request.name(), organizationId)).thenReturn(true);

        assertThrows(ResourceAlreadyExistsException.class,
                () -> clientService.createClient(organizationId, request));

        verify(clientRepository, never()).save(any());

    }

    @Test
    void shouldThrowWhenOrganizationNotFound() {

        UUID organizationId = UUID.randomUUID();

        CreateClientRequest request = new CreateClientRequest("Frontend");

        when(organizationRepository.findById(organizationId)).thenReturn(Optional.empty());

        assertThrows(ResourceNotFoundException.class,
                () -> clientService.createClient(organizationId, request)
        );

        verify(clientRepository, never()).save(any());
    }
}
