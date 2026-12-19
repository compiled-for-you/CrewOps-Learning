package com.crewops.backend.api;

import com.crewops.backend.service.CrewService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/crew")
public class CrewController {
    private final CrewService crewService;

    public CrewController(CrewService crewService) {
        this.crewService = crewService;
    }

    @GetMapping("/{crewId}")
    public CrewResponse getCrew(@PathVariable String crewId) {
        return crewService.getCrew(crewId);
    }
}
