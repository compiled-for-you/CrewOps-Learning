package com.crewops.bff.service;

import com.crewops.bff.api.CrewResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;

@Component
public class CrewBackendClient {
    private final RestClient restClient;

    public CrewBackendClient(@Value("${crew-backend.base-url}") String baseUrl) {
        this.restClient = RestClient.builder().baseUrl(baseUrl).build();
    }

    public CrewResponse getCrew(String crewId) {
        try {
            return restClient.get()
                    .uri("/api/crew/{crewId}", crewId)
                    .retrieve()
                    .body(CrewResponse.class);

        } catch (HttpClientErrorException.NotFound ex) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Crew member not found"
            );
        }
    }
}
