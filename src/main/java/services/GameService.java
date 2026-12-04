package services;

import models.GameModel;

public class GameService {

    final int MIN_PLAYERS = 1;
    final int MAX_PLAYERS = 4;

    public boolean playerCountIsInvalid(String playerCount) {
        return ((playerCount.isEmpty())
                || (!isInteger(playerCount))
                    || (Integer.parseInt(playerCount.trim()) < MIN_PLAYERS)
                        || (Integer.parseInt(playerCount.trim()) > MAX_PLAYERS));
    }

    public boolean userWantsToQuit(String input) {
        return (input == null);
    }

    private boolean isInteger(String playerCount) {
        try {
            int num = Integer.parseInt(playerCount.trim());
            return true;
        } catch(Exception e) {
            return false;
        }
    }

    public GameModel startGame(int numOfPlayers) {
        return new GameModel(numOfPlayers);
    }

    private static final int MAX_NAME_LENGTH = 20;

    public boolean playerNameIsInvalid(String input) {
        if (input == null || input.isBlank()) {
            return true;
        }
        String name = input.trim();
        return name.length() > MAX_NAME_LENGTH
                || !name.matches("[A-Za-z ]+");
        // regex match to ensure only a-z upper or lowercase
    }


}
