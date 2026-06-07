package com.yash.llmgateway.mapper;

import com.yash.llmgateway.dto.request.CreateClientRequest;
import com.yash.llmgateway.dto.response.CreateClientResponse;
import com.yash.llmgateway.entity.Client;
import com.yash.llmgateway.entity.Organization;
import org.springframework.stereotype.Component;

@Component
public class ClientMapper {

    public Client toEntity(CreateClientRequest req, Organization org, String apiKeyHash) {
        return Client.builder()
                .name(req.name())
                .organization(org)
                .apiKeyHash(apiKeyHash)
                .active(true)
                .build();
    }

    public CreateClientResponse toResponse(Client client, String apiKey) {
        return new CreateClientResponse(
                client.getId(),
                client.getName(),
                apiKey
        );
    }


}
