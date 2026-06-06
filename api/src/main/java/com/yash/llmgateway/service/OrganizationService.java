package com.yash.llmgateway.service;

import com.yash.llmgateway.dto.request.OrganizationRequest;
import com.yash.llmgateway.dto.response.OrganizationResponse;
import com.yash.llmgateway.entity.Organization;
import com.yash.llmgateway.exception.ResourceAlreadyExistsException;
import com.yash.llmgateway.mapper.OrganizationMapper;
import com.yash.llmgateway.repository.OrganizationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrganizationService {

    private final OrganizationRepository repository;
    private final OrganizationMapper organizationMapper;

    public OrganizationResponse createOrganization(OrganizationRequest request) {

        if(repository.existsByName(request.name())) {
            throw new ResourceAlreadyExistsException("Organization already exists");
        }

        Organization organization = organizationMapper.toEntity(request);

        Organization saved = repository.save(organization);

        return organizationMapper.toResponse(saved);
    }
}
