package com.crewops.backend.service;

import com.crewops.backend.api.CrewResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import org.springframework.web.server.ResponseStatusException;

@Service
public class CrewService {
    private final RestClient restClient;

    public CrewService(@Value("${downstream.base-url}") String baseUrl) {
        this.restClient = RestClient.builder().baseUrl(baseUrl).build();
    }

    public CrewResponse getCrew(String crewId) {
        try {
            return restClient.get()
                    .uri("/ns/crew/{crewId}", crewId)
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
