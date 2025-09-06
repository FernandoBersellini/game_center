package com.projeto_final.game_center.service;

import com.projeto_final.game_center.model.Game;
import com.projeto_final.game_center.model.GameDTO;
import com.projeto_final.game_center.model.UpdateGameCommand;
import com.projeto_final.game_center.repository.GameRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class GameService {
    private GameRepository gameRepository;

    public GameService(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    public ResponseEntity<List<GameDTO>> getAllGames() {
        List<Game> allGames = gameRepository.findAll();

        List<GameDTO> gameDTOS = allGames.stream().map(GameDTO::new).toList();

        return ResponseEntity.status(HttpStatus.OK).body(gameDTOS);
    }

    public ResponseEntity<GameDTO> getGameById(Long id) {
        Optional<Game> userOptional = gameRepository.findById(id);

        if (userOptional.isPresent()) {
            return ResponseEntity.status(HttpStatus.OK).body(new GameDTO(userOptional.get()));
        }

        throw new ResponseStatusException(HttpStatus.NOT_FOUND);
    }

    public ResponseEntity<String> postNewGame(Game game) {
        gameRepository.save(game);

        return ResponseEntity.status(HttpStatus.CREATED).body("Jogo criado com sucesso");
    }

    public ResponseEntity<String> updateGame(UpdateGameCommand command) {
        Optional<Game> userOptional = gameRepository.findById(command.getId());

        if (userOptional.isPresent()) {
            Game game = command.getGame();
            game.setId(command.getId());

            gameRepository.save(game);

            return ResponseEntity.status(HttpStatus.OK).body("Jogo atualizado com sucesso");
        }

        return ResponseEntity.status(HttpStatus.NO_CONTENT).body("Jogo não encontrado");
    }

    public ResponseEntity<String> deleteGame(Long id) {
        Optional<Game> userOptional = gameRepository.findById(id);

        if (userOptional.isPresent()) {
            gameRepository.deleteById(id);

            return ResponseEntity.status(HttpStatus.NO_CONTENT).body("Jogo deletado com sucesso");
        }

        return ResponseEntity.status(HttpStatus.NO_CONTENT).body("Jogo não encontrado");
    }
}
