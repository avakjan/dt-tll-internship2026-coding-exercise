Score Keeping Design

--AI was used for guidance and coming up with ideas--

This feature stores a match between 2 players and keeps only numeric score and a match result.

Data model:

- Match
  - id
  - playerOneId
  - playerTwoId
  - playerOneScore (starts at 0)
  - playerTwoScore (starts at 0)

API:

- POST /api/matches
  - creates a match from playerOneId and playerTwoId
- POST /api/matches/{matchId}/points/{playerId}
  - adds +1 point to that player in that match
- GET /api/matches/{matchId}/score
  - returns current score snapshot

Constraints:

- playerOneId and playerTwoId are required
- both players must already exist
- players must be different
- points can be added only to players that belong to the match
- match must exist

Corner cases:

- unknown matchId -> 404 (MatchNotFoundException)
- unknown playerId during create -> 404 (PlayerNotFoundException)
- same player used twice in create -> 400 (IllegalArgumentException)
- player not part of match when adding point -> 400 (IllegalArgumentException)
- match stores player IDs only (no FK relation), so deleting a player later does not auto-remove old matches
