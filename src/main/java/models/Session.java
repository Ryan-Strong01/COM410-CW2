package models;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/** One player's complete round: their own deck, target, guess and result. */
public class Session {

    private final Player player;
    private final Deck deck;
    private final CardNumber targetRank;
    private final int matchesRequired;

    private int cardsDrawn;
    private int matches;

    private final List<TurnRecord> history = new ArrayList<>();

    public Session(Player player) {
        this.player = Objects.requireNonNull(player, "Player must not be null");
        this.targetRank = Objects.requireNonNull(player.getTarget(), "Target must not be null");
        this.matchesRequired = validateMatches(player.getMatchesRequired());
        this.deck = new Deck();      // brand new shuffled deck per player
    }

    private static int validateMatches(int matchesRequired) {
        if (matchesRequired < 2 || matchesRequired > 4) {
            throw new IllegalArgumentException("Matches must be between 2 and 4");
        }
        return matchesRequired;
    }

    public Card dealCard() {
        if (isFinished()) {
            throw new IllegalStateException("This session is already finished");
        }
        Card card = deck.drawCard();
        cardsDrawn++;

        boolean isMatch = card.getNumber() == targetRank;
        if (isMatch) {
            matches++;
        }

        String commentary = "Card " + cardsDrawn + ": " + card.getNumber() + " of " + card.getType()
                + (isMatch ? " — match!" : " — not a match.");
        TurnRecord record = new TurnRecord(card, commentary, matches);
        history.add(record);

        if (isFinished()) {
            player.setScore(calculateScore());
        }
        return card;
    }

    /** Deals until the session ends (useful for "Computer" players, Level 7). */
    public void playToEnd() {
        // TODO: keep calling dealCard() until isFinished()
    }

    private double calculateScore() {
        return BigDecimal.valueOf(player.getGuess() - cardsDrawn)
                .divide(BigDecimal.valueOf(matchesRequired), 1, RoundingMode.HALF_UP)
                .doubleValue();
    }

    public boolean isFinished() {
        return matches >= matchesRequired || deck.getLength() == 0;
    }

    public Player getPlayer()            { return player; }
    public CardNumber getTargetRank()    { return targetRank; }
    public int getMatchesRequired()      { return matchesRequired; }
    public int getMatches()              { return matches; }
    public int getCardsDrawn()           { return cardsDrawn; }
    public int getCardsRemaining()       { return deck.getLength(); }
    public List<TurnRecord> getHistory() { return List.copyOf(history); }
    public TurnRecord getLastTurnRecord() {
        return history.isEmpty() ? null : history.get(history.size() - 1);
    }
}