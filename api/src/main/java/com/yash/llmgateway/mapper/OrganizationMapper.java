package com.yash.llmgateway.mapper;

import com.yash.llmgateway.dto.request.OrganizationRequest;
import com.yash.llmgateway.dto.response.OrganizationResponse;
import com.yash.llmgateway.entity.Organization;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OrganizationMapper {

    public Organization toEntity(OrganizationRequest request) {
        return Organization.builder()
                .name(request.name())
                .build();
    }

    public OrganizationResponse toResponse(Organization saved) {
        return new OrganizationResponse(
                saved.getId(),
                saved.getName()
        );
    }
}
