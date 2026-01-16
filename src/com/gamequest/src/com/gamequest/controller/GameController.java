package com.gamequest.controller; // Folder where this file lives

import com.gamequest.model.GameModel;
import com.gamequest.view.GameQuestView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import javax.swing.JOptionPane;
import java.util.LinkedList;
import java.util.Queue;

public class GameController {
    
    // A special line to remember the last 5 games you added
    private Queue<GameModel> recentQueue = new LinkedList<>();

    // Logic to keep the Recently Added list 
    public void addToRecent(GameModel game) {
        // If the line has 5 games, the oldest one must leave (First-In, First-Out)
        if (recentQueue.size() >= 5) {
            recentQueue.poll(); // Oldest game pops out of the line
        }
        recentQueue.offer(game); // Newest game joins the end of the line
    }

    // A window to let the screen see the recent games
    public Queue<GameModel> getRecentGames() {
        return recentQueue;
    }
    
    // Super-fast search shortcut using Binary Search
    public GameModel binarySearchById(int searchId) {
        // Binary Search ONLY works if games are in order!
        gameList.sort(Comparator.comparingInt(GameModel::getGameId));

        int low = 0;
        int high = gameList.size() - 1;

        // Keep cutting the list in half until we find the ID 
        while (low <= high) {
            int mid = low + (high - low) / 2; // Find the middle game
            GameModel midGame = gameList.get(mid);

            if (midGame.getGameId() == searchId) {
                return midGame; // Found it in the middle!
            }

            if (midGame.getGameId() < searchId) {
                low = mid + 1; // It's in the right half
            } else {
                high = mid - 1; // It's in the left half
            }
        }
        return null; // The ID isn't in our collection
    }

    private GameQuestView view; // The screen the controller talks to
    private List<GameModel> gameList = new ArrayList<>(); // main storage for all games 

    // Constructor: Connects the Brain to the Screen
    public GameController(GameQuestView view) {
        this.view = view;
    }

    // when you click the Login button
    public void initializeEventListeners() {
        if (this.view.getBtnLogin() != null) {
            this.view.getBtnLogin().addActionListener(e -> checkLogin());
        }
    }

    // Logic to add a new game to our shelf
    public boolean addGame(GameModel game) {
        // Checks if this ID or Name is already taken
        if (isDuplicate(game.getGameId(), game.getGameName())) {
            javax.swing.JOptionPane.showMessageDialog(view, 
                "Error: This Game ID or Name already exists!", 
                "Duplicate Entry", 
                javax.swing.JOptionPane.ERROR_MESSAGE);
            return false;
        } else {
            gameList.add(game); // Put it in the main list
            addToRecent(game); // Put it in the "Recent" list too
            return true; // Success!
        }
    }

    // Gives the whole list to the table to display
    public List<GameModel> getAllGames() {
        return gameList;
    }

    // Simple search for words 
    public List<GameModel> searchGames(String name) {
        List<GameModel> foundGames = new ArrayList<>();
        for (GameModel game : gameList) {
            // Check if the name typed is inside any game title
            if (game.getGameName().toLowerCase().contains(name.toLowerCase())) {
                foundGames.add(game);
            }
        }
        return foundGames;
    }

    // Removes a game using its ID
    public void deleteGame(int gameId) {
        gameList.removeIf(game -> game.getGameId() == gameId);
    }

    // Replaces an old game's info with new info
    public void updateGame(int id, GameModel updatedGame) {
        for (int i = 0; i < gameList.size(); i++) {
            if (gameList.get(i).getGameId() == id) {
                gameList.set(i, updatedGame); // Swaps old for new
                return;
            }
        }
    }

    // Checks if your username and password are correct
    public void checkLogin() {
        String user = view.getTxtUsername().getText();
        String pass = view.getTxtPassword().getText();

        if (user.equals("admin") && pass.equals("1234")) {
            view.showMainDashboard(); // Open the main home screen
        } else {
            javax.swing.JOptionPane.showMessageDialog(view, "Wrong Username or Password!");
        }
    }
    
    // Organizes games A to Z by their Name
    public void sortByName() {
        Collections.sort(gameList, (g1, g2) -> g1.getGameName().compareToIgnoreCase(g2.getGameName()));
    }
    
    // Organizes games Z to A
    public void sortByNameDescending() {
        Collections.sort(gameList, (g1, g2) -> g2.getGameName().compareToIgnoreCase(g1.getGameName()));
    }

    // Organizes games from Cheapest to Most Expensive
    public void sortByPriceLowToHigh() {
        Collections.sort(gameList, Comparator.comparingDouble(GameModel::getPrice));
    }

    // Organizes games from Most Expensive to Cheapest
    public void sortByPriceHighToLow() {
        Collections.sort(gameList, (g1, g2) -> Double.compare(g2.getPrice(), g1.getPrice()));
    }

    // Checks every game on the shelf to see if the ID or Name is already there
    public boolean isDuplicate(int id, String name) {
        for (GameModel game : gameList) {
            if (game.getGameId() == id || game.getGameName().equalsIgnoreCase(name)) {
                return true; 
            }
        }
        return false; 
    }
}