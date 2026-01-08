package tictactoe.web.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tictactoe.datasource.mapper.GameSessionMapper;
import tictactoe.datasource.repository.GameRepository;
import tictactoe.domain.model.GameSession;
import tictactoe.domain.service.TicTacToeService;
import tictactoe.web.mapper.BoardDtoMapper;
import tictactoe.web.mapper.GameSessionDtoMapper;
import tictactoe.web.model.GameSessionDto;

import java.util.UUID;

@RestController
@RequestMapping("/game")
public class GameController {

    private final TicTacToeService ticTacToeService;
    private final GameSessionDtoMapper gameSessionDtoMapper;
    private final GameRepository gameRepository;
    private final GameSessionMapper gameSessionMapper;

    public GameController(TicTacToeService ticTacToeService, GameSessionDtoMapper gameSessionDtoMapper, GameRepository gameRepository, GameSessionMapper gameSessionMapper) {
        this.ticTacToeService = ticTacToeService;
        this.gameSessionDtoMapper = gameSessionDtoMapper;
        this.gameRepository = gameRepository;
        this.gameSessionMapper = gameSessionMapper;
    }

    @PostMapping
    public ResponseEntity<GameSessionDto> createNewGame() {
        GameSession newSession = new GameSession();
        gameRepository.saveGame(gameSessionMapper.toEntity(newSession));
        return ResponseEntity.ok(gameSessionDtoMapper.toDto(newSession));


    }

    @PostMapping("/{sessionId}")
    public ResponseEntity<GameSessionDto> makeMove(
            @PathVariable UUID sessionId,
            @RequestBody GameSessionDto gameSessionDto
    ) {
        if (!sessionId.equals(gameSessionDto.getSessionId())) {
            return ResponseEntity.badRequest().body(null);
        }

        try {
            GameSession result = ticTacToeService.getNextMove(
                    gameSessionDto.getSessionId(),
                    gameSessionDtoMapper.toDomain(gameSessionDto).getBoard()
            );
            return ResponseEntity.ok(gameSessionDtoMapper.toDto(result));
        } catch (IllegalStateException e) {
            return ResponseEntity.badRequest().build();
        }
    }

}
