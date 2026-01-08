package tictactoe.web.model;

import java.util.UUID;

public class GameSessionDto {
    private final UUID sessionId;
    private final BoardDto board;

    public GameSessionDto(UUID sessionId, BoardDto board) {
        this.sessionId = sessionId;
        this.board = board;
    }

    public UUID getSessionId() {
        return sessionId;
    }

    public BoardDto getBoard() {
        return board;
    }
}
