package tictactoe.web.mapper;

import tictactoe.domain.model.GameSession;
import tictactoe.web.model.GameSessionDto;

public class GameSessionDtoMapper {
    private final BoardDtoMapper boardDtoMapper;

    public GameSessionDtoMapper(BoardDtoMapper boardDtoMapper) {
        this.boardDtoMapper = boardDtoMapper;
    }

    public GameSession toDomain(GameSessionDto gameSessionDto) {
        return new GameSession(
           (gameSessionDto.getSessionId()),
            boardDtoMapper.toDomain(gameSessionDto.getBoard())
        );
    }

    public GameSessionDto toDto(GameSession gameSession) {
        return new GameSessionDto(
            gameSession.getSessionId(),
            boardDtoMapper.toDto(gameSession.getBoard())
        );
    }
}
