package com.WebScrapperEpic.model;

import lombok.Data;

@Data
public class Game {

    public Game (String name, String price, String releaseDate){
        this.name = name;
        this.price = price;
        this.releaseDate = releaseDate;
    }

    public Game (){}

    private String name;
    private String price;
    private String releaseDate;

}
