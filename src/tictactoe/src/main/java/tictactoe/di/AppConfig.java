package tictactoe.di;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import tictactoe.datasource.mapper.BoardMapper;
import tictactoe.datasource.mapper.GameSessionMapper;
import tictactoe.datasource.repository.GameRepositoryImpl;
import tictactoe.datasource.repository.GameStorage;
import tictactoe.domain.service.TicTacToeServiceImpl;
import tictactoe.web.mapper.BoardDtoMapper;
import tictactoe.web.mapper.GameSessionDtoMapper;

import java.util.UUID;


@Configuration
public class AppConfig {

    @Bean
    public BoardMapper boardMapper() {
        return new BoardMapper();
    }

    @Bean
    public BoardDtoMapper boardDtoMapper() {
        return new BoardDtoMapper();
    }

    @Bean
    public GameSessionMapper gameSessionMapper(BoardMapper boardMapper) {
        return new GameSessionMapper(boardMapper);
    }

    @Bean
    public GameSessionDtoMapper gameSessionDtoMapper(BoardDtoMapper boardDtoMapper) {
        return new GameSessionDtoMapper(boardDtoMapper);
    }

    @Bean
    public GameStorage storage() {
        return new GameStorage();
    }

    @Bean
    public GameRepositoryImpl repository(GameStorage storage) {
        return new GameRepositoryImpl(storage);
    }

    @Bean
    public TicTacToeServiceImpl service(GameRepositoryImpl repository, GameSessionMapper gameSessionMapper) {
        return new TicTacToeServiceImpl(repository, gameSessionMapper);
    }
}
