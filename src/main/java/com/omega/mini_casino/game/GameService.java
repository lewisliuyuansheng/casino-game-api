package com.omega.mini_casino.game;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.*;
import java.util.List;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service
@RequiredArgsConstructor
public class GameService {

    private final GameRepository gameRepository;
    private static final Logger logger = LoggerFactory.getLogger(GameService.class);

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

    public Page<Game> getGamesByPage(int page, int size, String sortBy, String direction,
            String filter) {
        Sort sort = direction.equalsIgnoreCase("desc") ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);

        logger.info("Fetching games - Page: {}, Size: {}, SortBy: {}, Direction: {}, Filter: {}",
                page, size, sortBy, direction, filter);

        if (filter != null && !filter.isEmpty()) {
            return gameRepository.findByNameContainingIgnoreCase(filter, pageable);
        } else {
            return gameRepository.findAll(pageable);
        }
    }
}
