package com.vaibhav.footballagentai.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class TeamStatsResponse {

    private String team;

    private long matches;
    private long wins;
    private long draws;
    private long losses;
}