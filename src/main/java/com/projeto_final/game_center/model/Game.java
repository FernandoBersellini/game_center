package com.projeto_final.game_center.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "games")

public class Game {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "game_id")
    private Long id;

    @Column(name = "game_title")
    private String title;

    @Column(name = "game_description")
    private String description;

    @Column(name = "game_image")
    private String image;

    @Column(name = "game_price")
    private double price;
}
