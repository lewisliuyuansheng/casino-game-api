package com.omega.mini_casino.game;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class GameService {

    private final GameRepository gameRepository;

    public List<Game> getAllGames() {
        return gameRepository.findAll();
    }

    public List<Game> search(String searchTerm) {
        return gameRepository.search(searchTerm);
    }

    public Optional<Game> getGameById(Long id) {
        return gameRepository.findById(id);
    }

    public Game createGame(Game game) {
        return gameRepository.save(game);
    }

    public Optional<Game> updateGame(Long id, Game updatedGame) {
        return gameRepository.findById(id).map(existingGame -> {
            existingGame.setName(updatedGame.getName());
            existingGame.setUrl(updatedGame.getUrl());
            existingGame.setDescription(updatedGame.getDescription());
            existingGame.setMaxBet(updatedGame.getMaxBet());
            existingGame.setMinBet(updatedGame.getMinBet());
            existingGame.setWinningMultiplier(updatedGame.getWinningMultiplier());
            existingGame.setChanceOfWinning(updatedGame.getChanceOfWinning());
            return gameRepository.save(existingGame);
        });
    }

    public boolean deleteGame(Long id) {
        if (gameRepository.existsById(id)) {
            gameRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public int uploadGames(List<Game> games) {
        int insertedCount = 0;
        for (Game game : games) {
            gameRepository.save(game);
            insertedCount++;
        }
        return insertedCount;
    }
}