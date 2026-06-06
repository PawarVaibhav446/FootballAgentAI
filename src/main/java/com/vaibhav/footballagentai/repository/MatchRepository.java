package com.vaibhav.footballagentai.repository;

import com.vaibhav.footballagentai.entity.Match;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface MatchRepository extends JpaRepository<Match, Long> {

    long countByHomeTeam(String homeTeam);
    long countByAwayTeam(String awayTeam);

    @Query("""
    SELECT COUNT(m)
    FROM Match m
    WHERE
        (m.homeTeam = :team AND m.fullTimeResult = 'H')
        OR
        (m.awayTeam = :team AND m.fullTimeResult = 'A')
    """)
    long countWins(@Param("team") String team);

    @Query("""
    SELECT COUNT(m)
    FROM Match m
    WHERE
        (m.homeTeam = :team OR m.awayTeam = :team)
        AND m.fullTimeResult = 'D'
    """)
    long countDraws(@Param("team") String team);

    @Query("""
    SELECT COUNT(m)
    FROM Match m
    WHERE
        (m.homeTeam = :team AND m.fullTimeResult = 'A')
        OR
        (m.awayTeam = :team AND m.fullTimeResult = 'H')
    """)
    long countLosses(@Param("team") String team);


}