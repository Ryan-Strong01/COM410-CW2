package models;

import java.util.Objects;

/** Immutable snapshot of one dealt card and its commentary. */
public record TurnRecord(Card card, String commentary, int matchCount) {
    public TurnRecord {
        Objects.requireNonNull(card, "Card must not be null");
        Objects.requireNonNull(commentary, "Commentary must not be null");
        if (matchCount < 0) throw new IllegalArgumentException("Match count must not be negative");
    }
}
