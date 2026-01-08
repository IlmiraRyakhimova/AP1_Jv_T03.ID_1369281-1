package tictactoe.datasource.repository;

import tictactoe.datasource.model.GameSessionEntity;

import java.util.UUID;

public interface GameRepository {
    void saveGame(GameSessionEntity session);
    GameSessionEntity getGame(UUID sessionId);
}
