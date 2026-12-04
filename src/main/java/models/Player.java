package models;

import java.util.Objects;

public abstract class Player
{
    private final String name;
    private Double score;
    private final CardNumber target;
    private final int matchesRequired;
    private final int guess;

    protected Player(String name, CardNumber target, int matchesRequired, int guess) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Enter a name.");
        }
        if (matchesRequired < 2 || matchesRequired > 4) {
            throw new IllegalArgumentException("Matches must be between 2 and 4.");
        }
        if (guess < 1 || guess > 52) {
            throw new IllegalArgumentException("Guess must be between 1 and 52.");
        }
        this.name = name.trim();
        this.target = Objects.requireNonNull(target, "Target must not be null");
        this.matchesRequired = matchesRequired;
        this.guess = guess;
    }

    public String getName() {
        return this.name;
    }

    public Double getScore() {
        return this.score;
    }

    void setScore(double score) {
        this.score = score;
    }

    public CardNumber getTarget() {
        return this.target;
    }

    public int getMatchesRequired() {
        return this.matchesRequired;
    }

    public int getGuess() {
        return guess;
    }
}
