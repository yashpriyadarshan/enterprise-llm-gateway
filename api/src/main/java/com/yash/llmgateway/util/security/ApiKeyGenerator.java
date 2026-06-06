package com.yash.llmgateway.util.security;

import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class ApiKeyGenerator {

    public String generate() {

        return "lgw_live" + UUID.randomUUID().toString().replace("-", "");
    }
}
