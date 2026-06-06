package com.yash.llmgateway.service;

import com.yash.llmgateway.dto.request.OrganizationRequest;
import com.yash.llmgateway.dto.response.OrganizationResponse;
import com.yash.llmgateway.entity.Organization;
import com.yash.llmgateway.exception.ResourceAlreadyExistsException;
import com.yash.llmgateway.mapper.OrganizationMapper;
import com.yash.llmgateway.repository.OrganizationRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.UUID;

@ExtendWith(MockitoExtension.class)
class OrganizationServiceTest {

    @Mock
    private OrganizationRepository repository;

    @Mock
    private OrganizationMapper mapper;

    @InjectMocks
    private OrganizationService service;


    @Test
    void shouldCreateOrganization() {

        OrganizationRequest request = new OrganizationRequest("Netflix");

        UUID organizationId = UUID.randomUUID();

        Organization organization = Organization.builder()
                        .id(organizationId)
                        .name(request.name())
                        .build();

        OrganizationResponse response = new OrganizationResponse(organizationId, request.name());

        when(repository.existsByName("Netflix")).thenReturn(false);

        when(mapper.toEntity(request)).thenReturn(organization);

        when(repository.save(any(Organization.class))).thenReturn(organization);

        when(mapper.toResponse(organization)).thenReturn(response);

        OrganizationResponse result = service.createOrganization(request);

        assertNotNull(result);
        assertEquals("Netflix", response.name());

        verify(repository, times(1)).save(any(Organization.class));
    }

    @Test
    void shouldThrowExceptionWhenOrganizationAlreadyExists() {

        OrganizationRequest request = new OrganizationRequest("Netflix");

        when(repository.existsByName("Netflix")).thenReturn(true);

        assertThrows(ResourceAlreadyExistsException.class, () -> service.createOrganization(request));

        verify(repository, never()).save(any());
    }
}