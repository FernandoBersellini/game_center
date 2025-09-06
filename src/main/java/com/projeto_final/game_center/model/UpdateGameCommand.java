package com.projeto_final.game_center.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateGameCommand {
    private Long id;
    private Game game;

    public UpdateGameCommand(Long id, Game game) {
        this.id = id;
        this.game = game;
    }
}
