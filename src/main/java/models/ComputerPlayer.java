package models;

import java.util.Objects;
import java.util.Random;

public class ComputerPlayer extends Player {
    public ComputerPlayer() {
        this("Computer", new Random());
    }

    public ComputerPlayer(String name, Random random) {
        this(name, createSettings(Objects.requireNonNull(random, "Random must not be null")));
    }

    private ComputerPlayer(String name, Settings settings) {
        super(name, settings.target().getNumber(), settings.matches(),
                expectedDraw(settings.matches()));
    }

    private static Settings createSettings(Random random) {
        CardNumber[] ranks = CardNumber.values();
        return new Settings(new Card(CardType.SPADES, ranks[random.nextInt(ranks.length)]),
                2 + random.nextInt(3));
    }

    public static int expectedDraw(int matches) {
        if (matches < 2 || matches > 4) {
            throw new IllegalArgumentException("Matches must be between 2 and 4.");
        }
        return (int) Math.round(matches * 53.0 / 5.0);
    }

    public int calculateBestMatchesValue() {
        return getGuess();
    }

    private record Settings(Card target, int matches) {}
}
