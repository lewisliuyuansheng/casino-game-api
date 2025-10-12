package com.omega.mini_casino.game;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.boot.test.context.SpringBootTest;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Page;



@SpringBootTest
class GameServiceTest {

    private GameRepository gameRepository;
    private GameService gameService;

    @BeforeEach
    void setUp() {
        gameRepository = Mockito.mock(GameRepository.class);
        gameService = new GameService(gameRepository);
    }

    @Test
    void testUploadGames() {
        // Arrange
        Game game1 = new Game();
        Game game2 = new Game();
        List<Game> games = Arrays.asList(game1, game2);

        when(gameRepository.save(any(Game.class))).thenReturn(game1);

        // Act
        int result = gameService.uploadGames(games);

        // Assert
        assertEquals(2, result);
        verify(gameRepository, times(2)).save(any(Game.class));
    }

    @Test
    void testUploadGamesEmptyList() {
        // Arrange
        List<Game> games = Arrays.asList();

        // Act
        int result = gameService.uploadGames(games);

        // Assert
        assertEquals(0, result);
        verify(gameRepository, never()).save(any(Game.class));
    }

    @Test
    void testGetGamesByPageWithFilter() {
        // Arrange
        int page = 0;
        int size = 5;
        String sortBy = "name";
        String direction = "asc";
        String filter = "test";
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).ascending());
        Page<Game> mockPage = Mockito.mock(Page.class);

        when(gameRepository.findByNameContainingIgnoreCase(filter, pageable)).thenReturn(mockPage);

        // Act
        Page<Game> result = gameService.getGamesByPage(page, size, sortBy, direction, filter);

        // Assert
        assertEquals(mockPage, result);
        verify(gameRepository, times(1)).findByNameContainingIgnoreCase(filter, pageable);
        verify(gameRepository, never()).findAll(any(Pageable.class));
    }

    @Test
    void testGetGamesByPageWithoutFilter() {
        // Arrange
        int page = 0;
        int size = 5;
        String sortBy = "name";
        String direction = "desc";
        String filter = "";
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).descending());
        Page<Game> mockPage = Mockito.mock(Page.class);

        when(gameRepository.findAll(pageable)).thenReturn(mockPage);

        // Act
        Page<Game> result = gameService.getGamesByPage(page, size, sortBy, direction, filter);

        // Assert
        assertEquals(mockPage, result);
        verify(gameRepository, times(1)).findAll(pageable);
        verify(gameRepository, never()).findByNameContainingIgnoreCase(anyString(),
                any(Pageable.class));
    }

    @Test
    void testGetGamesByPageWithNullFilter() {
        // Arrange
        int page = 0;
        int size = 5;
        String sortBy = "name";
        String direction = "asc";
        String filter = null;
        Pageable pageable = PageRequest.of(page, size, Sort.by(sortBy).ascending());
        Page<Game> mockPage = Mockito.mock(Page.class);

        when(gameRepository.findAll(pageable)).thenReturn(mockPage);

        // Act
        Page<Game> result = gameService.getGamesByPage(page, size, sortBy, direction, filter);

        // Assert
        assertEquals(mockPage, result);
        verify(gameRepository, times(1)).findAll(pageable);
        verify(gameRepository, never()).findByNameContainingIgnoreCase(anyString(),
                any(Pageable.class));
    }
}
