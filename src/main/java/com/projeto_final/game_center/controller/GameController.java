package com.projeto_final.game_center.controller;

import com.projeto_final.game_center.model.Game;
import com.projeto_final.game_center.model.GameDTO;
import com.projeto_final.game_center.model.UpdateGameCommand;
import com.projeto_final.game_center.service.GameService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/games/")
public class GameController {
    private final GameService gameService;

    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @GetMapping("viewGames")
    public ResponseEntity<List<GameDTO>> viewGames() {
       return gameService.getAllGames();
    }

    @GetMapping("viewOneGame/{id}")
    public ResponseEntity<GameDTO> viewOneGame(@PathVariable Long id) {
        return gameService.getGameById(id);
    }

    @PostMapping("newGame")
    public ResponseEntity<String> newGame(@RequestBody Game game) {
        return gameService.postNewGame(game);
    }

    @PutMapping("updateGame/{id}")
    public ResponseEntity<String> updateGame(@RequestBody Game game, @PathVariable Long id) {
        return gameService.updateGame(new UpdateGameCommand(id,game));
    }

    @DeleteMapping("deleteGame/{id}")
    public ResponseEntity<String> deleteGame(@PathVariable Long id) {
        return gameService.deleteGame(id);
    }
}
