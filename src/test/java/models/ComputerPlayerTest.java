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
}
