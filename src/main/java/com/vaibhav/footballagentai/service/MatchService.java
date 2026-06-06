package com.vaibhav.footballagentai.service;

import com.vaibhav.footballagentai.dto.TeamStatsResponse;
import com.vaibhav.footballagentai.repository.MatchRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MatchService {

    private final MatchRepository matchRepository;

    public long getTotalMatches() {
        return matchRepository.count();
    }

    public TeamStatsResponse getTeamStats(String team) {

        long homeMatches =
                matchRepository.countByHomeTeam(team);

        long awayMatches =
                matchRepository.countByAwayTeam(team);

        long matches = homeMatches + awayMatches;

        long wins =
                matchRepository.countWins(team);

        long draws =
                matchRepository.countDraws(team);

        long losses =
                matchRepository.countLosses(team);

        return new TeamStatsResponse(
                team,
                matches,
                wins,
                draws,
                losses
        );
    }

}