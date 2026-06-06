package com.vaibhav.footballagentai.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "matches")
@Getter
@Setter
public class Match {

    @Id
    private Long id;

    private String season;

    @Column(name = "match_date")
    private LocalDate matchDate;

    @Column(name = "home_team")
    private String homeTeam;

    @Column(name = "away_team")
    private String awayTeam;

    @Column(name = "full_time_result")
    private String fullTimeResult;
}