package com.dynatrace.pong.controller;

import com.dynatrace.pong.dto.CreateMatchRequest;
import com.dynatrace.pong.dto.MatchScoreResponse;
import com.dynatrace.pong.service.MatchService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/matches")
public class MatchController {

    private final MatchService matchService;

    public MatchController(MatchService matchService) {
        this.matchService = matchService;
    }

    @PostMapping
    public ResponseEntity<MatchScoreResponse> createMatch(@Valid @RequestBody CreateMatchRequest request) {
        return new ResponseEntity<>(matchService.createMatch(request), HttpStatus.CREATED);
    }

    @PostMapping("/{matchId}/points/{playerId}")
    public ResponseEntity<MatchScoreResponse> addPoint(
            @PathVariable Long matchId,
            @PathVariable Long playerId
    ) {
        return ResponseEntity.ok(matchService.addPoint(matchId, playerId));
    }

    @GetMapping("/{matchId}/score")
    public ResponseEntity<MatchScoreResponse> getScore(@PathVariable Long matchId) {
        return ResponseEntity.ok(matchService.getScore(matchId));
    }
}
