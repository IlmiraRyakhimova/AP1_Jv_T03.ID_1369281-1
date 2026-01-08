package tictactoe.datasource.mapper;

import tictactoe.datasource.model.GameSessionEntity;
import tictactoe.domain.model.GameSession;

public class GameSessionMapper {

    private final BoardMapper boardMapper;

    public GameSessionMapper(BoardMapper boardMapper) {
        this.boardMapper = boardMapper;
    }

    public GameSession toDomain (GameSessionEntity gameSessionEntity) {
        return new GameSession(
            gameSessionEntity.getGameSessionId(),
            boardMapper.toDomain(gameSessionEntity.getBoard())
        );
    }

    public GameSessionEntity toEntity (GameSession gameSession) {
        return new GameSessionEntity(
            gameSession.getSessionId(),
            boardMapper.toEntity(gameSession.getBoard())
        );
    }
}
