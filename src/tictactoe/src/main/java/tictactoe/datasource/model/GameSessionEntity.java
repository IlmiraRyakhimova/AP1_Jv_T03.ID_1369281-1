package tictactoe.datasource.model;


import java.util.UUID;

public class GameSessionEntity {
    private final UUID gameSessionId;
    private final BoardEntity board;

    public GameSessionEntity() {
        this.gameSessionId = UUID.randomUUID();
        this.board = new BoardEntity();
    }

    public GameSessionEntity(UUID gameSessionId, BoardEntity board) {
        this.gameSessionId = gameSessionId;
        this.board = board;
    }

    public UUID getGameSessionId() {
        return gameSessionId;
    }
    public BoardEntity getBoard() {
        return board;
    }
}
