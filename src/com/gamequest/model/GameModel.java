package com.gamequest.model;

public class GameModel {
   
    private int gameId; // This is like a name tag for each game so we don't mix them up
    private String gameName;// The name of the game (e.g., "Minecraft")
    private String genre;// The type of game (e.g., "Action" or "Puzzle")
    private double price;// How much the game costs at the store

    // This part builds the game "package" using the details above
    public GameModel(int gameId, String gameName, String genre, double price) {
        this.gameId = gameId;
        this.gameName = gameName;
        this.genre = genre;
        this.price = price;
    }

    //These help the computer "read" the details later
    
    public int getGameId() {
        return gameId;
    }

    public String getGameName() {
        return gameName;
    }

    public String getGenre() {
        return genre;
    }

    public double getPrice() {
        return price;
    }

    // Setters: These let us "Update" the card if the price changes.
    public void setPrice(double price) {
        this.price = price;
    }
}