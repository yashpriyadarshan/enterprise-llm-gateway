package com.yash.llmgateway.controller;

import com.yash.llmgateway.dto.request.CreateClientRequest;
import com.yash.llmgateway.dto.response.ApiResponse;
import com.yash.llmgateway.dto.response.CreateClientResponse;
import com.yash.llmgateway.service.ClientService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@Slf4j
@RestController
@RequestMapping("/api/organizations/{organizationId}/clients")
@RequiredArgsConstructor
public class ClientController {

    private final ClientService clientService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<CreateClientResponse> createClient(
            @PathVariable UUID organizationId,
            @Valid @RequestBody CreateClientRequest request) {

        CreateClientResponse response = clientService.createClient(organizationId, request);

        return ApiResponse.<CreateClientResponse>builder()
                .success(true)
                .message("Client created successfully")
                .data(response)
                .build();
    }
}
