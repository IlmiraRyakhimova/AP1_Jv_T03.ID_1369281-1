package tictactoe.domain.service;

import tictactoe.datasource.mapper.GameSessionMapper;
import tictactoe.datasource.repository.GameRepository;
import tictactoe.domain.model.Board;
import tictactoe.domain.model.GameSession;
import tictactoe.web.mapper.GameSessionDtoMapper;
import tictactoe.web.model.GameSessionDto;

import java.util.UUID;

public class TicTacToeServiceImpl implements TicTacToeService {
    private static final int COMPUTER = 1;
    private static final int HUMAN = 2;
    private static final int DRAW = 0;

    private final GameRepository gameRepository;
    private final GameSessionMapper gameSessionMapper;

    public TicTacToeServiceImpl(GameRepository gameRepository, GameSessionMapper gameSessionMapper) {
        this.gameRepository = gameRepository;
        this.gameSessionMapper = gameSessionMapper;
    }

    @Override
    public GameSession getNextMove(UUID sessionId, Board newBoard) {

        if (!isGameValid(sessionId, newBoard)) {
            throw new IllegalStateException("Invalid game state");
        }

        int[][] newBoardArray = newBoard.getBoard();

        if (checkWinner(newBoardArray) != 0 || !hasMovesLeft(newBoardArray)) {
            GameSession session = new GameSession(sessionId, new Board(newBoardArray));
            gameRepository.saveGame(gameSessionMapper.toEntity(session));
            return session;
        }




        int bestScore = Integer.MIN_VALUE;
        int bestRow = -1, bestCol = -1;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (newBoardArray[i][j] == 0) {
                    newBoardArray[i][j] = COMPUTER;
                    int score = minimax(newBoardArray, false);
                    newBoardArray[i][j] = 0;
                    if (score > bestScore) {
                        bestScore = score;
                        bestRow = i;
                        bestCol = j;
                    }
                }
            }
        }

        if (bestRow != -1 && bestCol != -1) {
            newBoardArray[bestRow][bestCol] = COMPUTER;
        } else {
            throw new IllegalStateException("No valid moves found");
        }

        GameSession updatedSession = new GameSession(sessionId, new Board(newBoardArray));

        gameRepository.saveGame(gameSessionMapper.toEntity(updatedSession));
        return updatedSession;
    }



    @Override
    public boolean isGameValid(UUID sessionId, Board newBoard) {

        GameSession session = gameSessionMapper.toDomain(gameRepository.getGame(sessionId));

        if (session == null) {
            throw new IllegalStateException("No game found");
        }

        int[][] prevBoard = session.getBoard().getBoard();
        if (checkWinner(prevBoard) != 0 || !hasMovesLeft(prevBoard)) {
            throw new IllegalStateException("Game is already finished");
        }

        int[][] prevBoardArray = session.getBoard().getBoard();
        int[][] newBoardArray = newBoard.getBoard();
        int diffCount = 0;
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (prevBoardArray[i][j] != newBoardArray[i][j]) {
                    if (prevBoardArray[i][j] == 0 && newBoardArray[i][j] == HUMAN) {
                        diffCount++;
                    } else {
                        return false;
                    }
                }
            }
        }
        return diffCount == 1;
    }

    @Override
    public boolean isGameOver(UUID sessionId) {
        GameSession session = gameSessionMapper.toDomain(gameRepository.getGame(sessionId));
         Board board = session.getBoard();
         return !hasMovesLeft(board.getBoard());

    }

    private int checkWinner(int[][] board) {
        for (int i = 0; i < 3; i++) {
            if (board[i][0] != 0 && board[i][0] == board[i][1] && board[i][1] == board[i][2]) {
                return board [i][0];
            }

            if (board[0][i] != 0 && board[0][i] == board[1][i] && board[1][i] == board[2][i]) {
                return board[0][i];
            }
        }

        if (board[0][0] != 0 && board[0][0] == board[1][1] && board[1][1] == board[2][2]) {
            return board[0][0];
        }

        if (board[0][2] != 0 && board [0][2] == board[1][1] && board[1][1] == board[2][0]) {
            return board[0][2];
        }

        return 0;

    }

    private boolean hasMovesLeft(int[][] board) {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                if (board[i][j] == 0) {
                    return true;
                }
            }
        }
        return false;
    }

    private int minimax(int[][] board, boolean isMax) {
        int winner = checkWinner(board);
        if (winner == COMPUTER) return 10;
        if (winner == HUMAN) return -10;
        if (!hasMovesLeft(board)) return DRAW;

        if (isMax) {
            int bestScore = Integer.MIN_VALUE;
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (board[i][j] == 0) {
                        board[i][j] = 1;
                        int score = minimax(board, false);
                        board[i][j] = 0;
                        bestScore = Math.max(bestScore, score);
                    }
                }
            }
            return bestScore;
        } else {
            int bestScore = Integer.MAX_VALUE;
            for (int i = 0; i < 3; i++) {
                for (int j = 0; j < 3; j++) {
                    if (board[i][j] == 0) {
                        board[i][j] = 2;
                        int score = minimax(board, true);
                        board[i][j] = 0;
                        bestScore = Math.min(bestScore, score);
                    }
                }
            }
            return bestScore;
        }
    }
}
