package com.projeto_final.game_center.model;

import lombok.Data;

@Data
public class GameDTO {
    private String title;
    private String image;
    private double price;

    public GameDTO(Game game) {
        this.title = game.getTitle();
        this.image = game.getImage();
        this.price = game.getPrice();
    }
}
