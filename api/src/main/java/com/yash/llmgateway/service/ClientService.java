package com.yash.llmgateway.service;

import com.yash.llmgateway.dto.request.CreateClientRequest;
import com.yash.llmgateway.dto.response.CreateClientResponse;
import com.yash.llmgateway.entity.Client;
import com.yash.llmgateway.entity.Organization;
import com.yash.llmgateway.exception.ResourceAlreadyExistsException;
import com.yash.llmgateway.exception.ResourceNotFoundException;
import com.yash.llmgateway.mapper.ClientMapper;
import com.yash.llmgateway.repository.ClientRepository;
import com.yash.llmgateway.repository.OrganizationRepository;
import com.yash.llmgateway.util.security.ApiKeyGenerator;
import com.yash.llmgateway.util.security.HashUtil;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class ClientService {

    private final ClientRepository clientRepository;

    private final OrganizationRepository organizationRepository;

    private final ClientMapper clientMapper;

    private final ApiKeyGenerator apiKeyGenerator;

    private final HashUtil hashUtil;

    public CreateClientResponse createClient(UUID organizationId, CreateClientRequest request) {

        Organization organization = organizationRepository.findById(organizationId).orElseThrow(
                () -> new ResourceNotFoundException("Organization Not Found"));

        if (clientRepository.existsByNameAndOrganization_Id(request.name(), organizationId)) {
            throw new ResourceAlreadyExistsException("Client with name " + request.name() + " already exists");
        }

        String apiKey = apiKeyGenerator.generate();

        String apiKeyHash = hashUtil.sha256(apiKey);

        Client client = clientMapper.toEntity(request, organization, apiKeyHash);

        Client saved = clientRepository.save(client);

        return clientMapper.toResponse(saved, apiKey);
    }
}
