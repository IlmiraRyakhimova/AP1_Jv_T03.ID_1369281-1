package tictactoe.datasource.repository;

import tictactoe.datasource.model.GameSessionEntity;

import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class GameStorage {
    private final ConcurrentMap<UUID, GameSessionEntity> games = new ConcurrentHashMap<>();

    public void saveGame(GameSessionEntity session) {
        games.put(session.getGameSessionId(), session);
    }

    public GameSessionEntity getGame(UUID sessionId) {
        return games.get(sessionId);
    }
}
