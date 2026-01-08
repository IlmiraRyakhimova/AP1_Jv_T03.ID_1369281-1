package tictactoe.domain.model;

import java.util.UUID;

public class GameSession {
    private final UUID sessionId;
    private final Board board;

    public GameSession() {
        this.sessionId = UUID.randomUUID();
        this.board = new Board();
    }

    public GameSession(UUID sessionId, Board board) {
        this.sessionId = sessionId;
        this.board = board;
    }

    public UUID getSessionId() {
        return sessionId;
    }
    public Board getBoard() {
        return board;
    }


}
