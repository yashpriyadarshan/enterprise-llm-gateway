package com.yash.llmgateway.controller;

import com.yash.llmgateway.dto.OrganizationRequest;
import com.yash.llmgateway.dto.OrganizationResponse;
import com.yash.llmgateway.entity.Organization;
import com.yash.llmgateway.service.OrganizationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/organizations")
@RequiredArgsConstructor
public class OrganizationController {

    private final OrganizationService organizationService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrganizationResponse createOrganization(@Valid @RequestBody OrganizationRequest request) {
        return organizationService.createOrganization(request);
    }
}
