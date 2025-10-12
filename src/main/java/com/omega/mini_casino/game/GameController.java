package com.omega.mini_casino.game;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.omega.mini_casino.base.ApiResponse;

import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;
import org.springframework.data.domain.Page;

@RestController
@RequestMapping("/api/games")
@RequiredArgsConstructor
public class GameController {

    private final GameService gameService;
    private final ObjectMapper objectMapper;

    @GetMapping
    public ResponseEntity<List<Game>> getAllGames() {
        return ResponseEntity.ok(gameService.getAllGames());
    }

    @GetMapping("/search")
    public ResponseEntity<List<Game>> search(@RequestParam("q") String q) {
        return ResponseEntity.ok(gameService.search(q));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Game> getGameById(@PathVariable Long id) {
        return gameService.getGameById(id).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Game> createGame(@RequestBody Game game) {
        return ResponseEntity.ok(gameService.createGame(game));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Game> updateGame(@PathVariable Long id, @RequestBody Game game) {
        return gameService.updateGame(id, game).map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteGame(@PathVariable Long id) {
        return gameService.deleteGame(id) ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }

    @PostMapping("/upload")
    public ResponseEntity<String> uploadGames(@RequestParam("file") MultipartFile file) {
        try {
            if (file.isEmpty()) {
                return ResponseEntity.badRequest().body("Uploaded file is empty");
            }
            List<Game> games = objectMapper.readValue(file.getInputStream(),
                    new TypeReference<List<Game>>() {});
            int insertedCount = gameService.uploadGames(games);
            return ResponseEntity.ok("Successfully inserted " + insertedCount + " games");
        } catch (IOException e) {
            return ResponseEntity.badRequest().body("Failed to parse JSON file: " + e.getMessage());
        }
    }

    @GetMapping("/page")
    public ResponseEntity<ApiResponse<Page<Game>>> getGamesByPage(
            @RequestParam(defaultValue = "0") int page, @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction,
            @RequestParam(required = false) String filter) {
        Page<Game> games = gameService.getGamesByPage(page, size, sortBy, direction, filter);

        return ResponseEntity.status(HttpStatus.OK)
                .body(ApiResponse.<Page<Game>>builder().success(true).message("Page successful")
                        .data(games).httpStatus(HttpStatus.OK.value()).build());
    }
}
