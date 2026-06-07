package com.yash.llmgateway.controller;

import com.yash.llmgateway.dto.response.ApiResponse;
import com.yash.llmgateway.dto.request.OrganizationRequest;
import com.yash.llmgateway.dto.response.OrganizationResponse;
import com.yash.llmgateway.service.OrganizationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/organizations")
@RequiredArgsConstructor
public class OrganizationController {

    private final OrganizationService organizationService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<OrganizationResponse> createOrganization(@Valid @RequestBody OrganizationRequest request) {
        return ApiResponse.<OrganizationResponse>builder()
                .success(true)
                .message("Organization created successfully")
                .data(organizationService.createOrganization(request))
                .build();
    }
}