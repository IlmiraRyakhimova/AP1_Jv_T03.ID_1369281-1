package tictactoe.datasource.repository;

import tictactoe.datasource.model.GameSessionEntity;

import java.util.UUID;

public class GameRepositoryImpl implements GameRepository {

    private final GameStorage gameStorage;

    public GameRepositoryImpl(GameStorage gameStorage) {
        this.gameStorage = gameStorage;
    }

    @Override
    public void saveGame(GameSessionEntity session) {
        gameStorage.saveGame(session);

    }

    @Override
    public GameSessionEntity getGame(UUID sessionId) {
        return gameStorage.getGame(sessionId);
    }
}
