package models;

import java.util.ArrayList;
import java.util.List;

public class GameModel {

    private static final int MIN_PLAYERS = 1;
    private static final int MAX_PLAYERS = 4;

    private final int numberOfPlayers;
    private final List<Session> sessions = new ArrayList<>();
    private Session currentSession;

    public GameModel(int numberOfPlayers) {
        if (numberOfPlayers < MIN_PLAYERS || numberOfPlayers > MAX_PLAYERS) {
            throw new IllegalArgumentException("Number of players must be between 1 and 4");
        }
        this.numberOfPlayers = numberOfPlayers;
    }

    public Session startSession(Player player) {
        // TODO: throw IllegalStateException if isOver()
        // TODO: throw IllegalStateException if the current session isn't finished yet
        // TODO: create a new Session(player), add it to sessions, return it
        if ((currentSession != null) && // if game hasn't started, currentSession will be null
                gameIsOver()) {
            throw new RuntimeException("no more sessions can be created for this game");
        }

        if (!currentSession.isFinished()) {
            throw new RuntimeException("session cannot be initialised while another one is ongoing");
        }

        return null;
    }

    public Session getCurrentSession() {
        return currentSession;
    }

    public boolean gameIsOver() {
        return (sessions.size() == numberOfPlayers);
    }

    public int getNextPlayerNumber() {
        // TODO: sessions.size() + 1
        return 0;
    }

    public Player getWinner() {
        // TODO: only valid once isOver(); loop through sessions, keep the highest score
        //       decide what happens with a tie and explain it in your design doc
        return null;
    }

    public List<Session> getSessions() {
        return List.copyOf(sessions);
    }

    public int getNumberOfPlayers() {
        return numberOfPlayers;
    }
}