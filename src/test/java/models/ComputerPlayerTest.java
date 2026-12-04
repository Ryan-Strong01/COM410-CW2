package models;

import org.junit.jupiter.api.Test;

import java.util.EnumSet;
import java.util.Random;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ComputerPlayerTest {
    @Test
    public void expectedValueIsRoundedForEachMatchCount() {
        assertEquals(21, ComputerPlayer.expectedDraw(2));
        assertEquals(32, ComputerPlayer.expectedDraw(3));
        assertEquals(42, ComputerPlayer.expectedDraw(4));
        assertThrows(IllegalArgumentException.class, () -> ComputerPlayer.expectedDraw(1));
        assertThrows(IllegalArgumentException.class, () -> ComputerPlayer.expectedDraw(5));
    }

    @Test
    public void computerGeneratesParametersAndUsesExpectedGuess() {
        Random random = new Random(42);
        Set<CardNumber> ranks = EnumSet.noneOf(CardNumber.class);
        Set<Integer> matches = new java.util.HashSet<>();
        for (int i = 0; i < 1000; i++) {
            ComputerPlayer player = new ComputerPlayer("Computer", random);
            ranks.add(player.getTarget().getNumber());
            matches.add(player.getMatchesRequired());
            assertEquals(ComputerPlayer.expectedDraw(player.getMatchesRequired()), player.getGuess());
            assertTrue(player.getGuess() >= 1 && player.getGuess() <= 52);
        }
        assertEquals(EnumSet.allOf(CardNumber.class), ranks);
        assertEquals(Set.of(2, 3, 4), matches);
    }
}
