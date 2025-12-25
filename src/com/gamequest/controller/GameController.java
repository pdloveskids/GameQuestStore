package com.gamequest.controller;

import com.gamequest.model.GameModel;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class GameController {
    // This is our big storage box where we keep all the games
    private List<GameModel> gameList = new ArrayList<>();

    // This puts a new game into our storage box
    public void addGame(GameModel game) {
        gameList.add(game);
    }

    // This shows us everything currently in our storage box
    public List<GameModel> getAllGames() {
        return gameList;
    }

    // This looks through the box to find games that match a name
    public List<GameModel> searchGames(String name) {
        List<GameModel> foundGames = new ArrayList<>();
        for (GameModel game : gameList) {
            // If the name we are looking for is inside the game's name, add it to the results
            if (game.getGameName().toLowerCase().contains(name.toLowerCase())) {
                foundGames.add(game);
            }
        }
        return foundGames;
    }

   // This finds a game by its number and tosses it out
    public void deleteGame(int gameId) {
        // We look for the game that matches the ID and remove it
        gameList.removeIf(game -> game.getGameId() == gameId);
    }

    // This lines up the games from the cheapest price to the most expensive
    public void sortByPrice() {
        Collections.sort(gameList, Comparator.comparingDouble(GameModel::getPrice));
    }
    public void updateGame(int id, GameModel updatedGame) {
    for (int i = 0; i < gameList.size(); i++) {
        // Find the game that matches the ID
        if (gameList.get(i).getGameId() == id) {
            // Replace the old game with the new one
            gameList.set(i, updatedGame);
            return;
        }
    }
}
}