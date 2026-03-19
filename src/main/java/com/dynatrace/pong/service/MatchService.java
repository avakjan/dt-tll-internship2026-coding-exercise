package com.dynatrace.pong.service;

import com.dynatrace.pong.dto.CreateMatchRequest;
import com.dynatrace.pong.dto.MatchScoreResponse;
import com.dynatrace.pong.exception.MatchNotFoundException;
import com.dynatrace.pong.exception.PlayerNotFoundException;
import com.dynatrace.pong.model.Match;
import com.dynatrace.pong.repository.MatchRepository;
import com.dynatrace.pong.repository.PlayerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class MatchService {
    
    private final MatchRepository matchRepository;
    private final PlayerRepository playerRepository;

    public MatchService(MatchRepository matchRepository, PlayerRepository playerRepository) {
        this.matchRepository = matchRepository;
        this.playerRepository = playerRepository;
    }

    public MatchScoreResponse createMatch(CreateMatchRequest request) {
        if (request.getPlayerOneId().equals(request.getPlayerTwoId())) {
            throw new IllegalArgumentException("Players must be different");
        }

        if (!playerRepository.existsById(request.getPlayerOneId())) {
            throw new PlayerNotFoundException(request.getPlayerOneId());
        }
        if (!playerRepository.existsById(request.getPlayerTwoId())) {
            throw new PlayerNotFoundException(request.getPlayerTwoId());
        }

        Match saved = matchRepository.save(new Match(request.getPlayerOneId(), request.getPlayerTwoId()));
        return toResponse(saved);
    }

    public MatchScoreResponse addPoint(Long matchId, Long playerId) {
        Match match = matchRepository.findById(matchId)
                .orElseThrow(() -> new MatchNotFoundException(matchId));

        if (playerId.equals(match.getPlayerOneId())) {
            match.setPlayerOneScore(match.getPlayerOneScore() + 1);
        } else if (playerId.equals(match.getPlayerTwoId())) {
            match.setPlayerTwoScore(match.getPlayerTwoScore() + 1);
        } else {
            throw new IllegalArgumentException("Player " + playerId + " is not part of match " + matchId);
        }

        Match saved = matchRepository.save(match);
        return toResponse(saved);
    }

    @Transactional(readOnly = true)
    public MatchScoreResponse getScore(Long matchId) {
        Match match = matchRepository.findById(matchId)
                .orElseThrow(() -> new MatchNotFoundException(matchId));
        return toResponse(match);
    }

    private MatchScoreResponse toResponse(Match match) {
        return new MatchScoreResponse(
                match.getId(),
                match.getPlayerOneId(),
                match.getPlayerTwoId(),
                match.getPlayerOneScore(),
                match.getPlayerTwoScore()
        );
    }
}
