package com.gamequest.model; // This tells the computer which folder this file lives in

public class GameModel { // A blueprint for creating a Game object
    private int gameId; // Box that holds the unique ID number of the game
    private String gameName; // Box that holds the title of the game
    private String genre; // Box that holds the type of game (like Action or RPG)
    private double price; // Box that holds the cost (using decimals for cents)
    private int rating; // Box that holds the star rating (like 1 to 5 stars)

    // Constructor or "Builder"
    public GameModel(int gameId, String gameName, String genre, double price, int rating) {
        this.gameId = gameId; // Takes the ID we were given and save it into our box
        this.gameName = gameName; // Save the name we were given into our box
        this.genre = genre; // Save the genre we were given into our box
        this.price = price; // Save the price we were given into our box
        this.rating = rating; // Save the rating we were given into our box
    }
    
    // Getters
    public int getGameId() {
        return gameId; // Hand over the ID number when asked
    }

    public String getGameName() {
        return gameName; // Hand over the name of the game when asked
    }

    public String getGenre() {
        return genre; // Hand over the genre type when asked
    }

    public double getPrice() {
        return price; // Hand over the price when asked
    }

    public int getRating() {
        return rating; // Hand over the star rating when asked
    }
}