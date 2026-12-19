package com.crewops.bff.api;

import com.crewops.bff.service.CrewBackendClient;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/crew")
public class CrewController {
    private final CrewBackendClient client;

    public CrewController(CrewBackendClient client) {
        this.client = client;
    }

    @GetMapping("/{crewId}")
    public CrewResponse getCrew(@PathVariable String crewId) {
        return client.getCrew(crewId);
    }
}
