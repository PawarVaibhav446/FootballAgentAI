package com.vaibhav.footballagentai.controller;

import com.vaibhav.footballagentai.dto.MatchCountResponse;
import com.vaibhav.footballagentai.dto.TeamStatsResponse;
import com.vaibhav.footballagentai.service.MatchService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class MatchController {

    private final MatchService matchService;

    @GetMapping("/count")
    public MatchCountResponse getCount() {

        return new MatchCountResponse(
                matchService.getTotalMatches()
        );
    }

    @GetMapping("/team/{team}")
    public TeamStatsResponse getTeamStats(
            @PathVariable String team) {
        return matchService.getTeamStats(team);
    }
}