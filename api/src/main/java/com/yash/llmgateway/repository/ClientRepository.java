package com.yash.llmgateway.repository;

import com.yash.llmgateway.entity.Client;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface ClientRepository extends JpaRepository<Client, UUID> {

    boolean existsByNameAndOrganization_Id(String name, UUID organizationId);

    Optional<Client> findByApiKeyHash(String apiKeyHash);
}