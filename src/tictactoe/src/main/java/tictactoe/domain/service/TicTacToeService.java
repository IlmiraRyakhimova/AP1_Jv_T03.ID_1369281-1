package tictactoe.domain.service;

import tictactoe.domain.model.Board;
import tictactoe.domain.model.GameSession;

import java.util.UUID;

public interface TicTacToeService {
    GameSession getNextMove(UUID sessionId, Board newBoard);
    boolean isGameValid(UUID sessionId, Board newBoard);
    boolean isGameOver(UUID sessionId);

}
