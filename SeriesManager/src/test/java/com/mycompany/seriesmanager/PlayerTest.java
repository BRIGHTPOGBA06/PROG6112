package com.mycompany.seriesmanager;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Player class (demonstrates inheritance from Person).
 */
public class PlayerTest {

    @Test
    public void testPlayerInheritance() {
        Player player = new Player("Bright", "Forward");

        // Inherited from Person
        assertEquals("Bright", player.getName(), "Player should inherit name from Person");

        // Defined in Player
        assertEquals("Forward", player.getPosition(), "Player should have its own position field");
    }

    @Test
    public void testPlayerDifferentValues() {
        Player player = new Player("Alex", "Goalkeeper");

        assertEquals("Alex", player.getName(), "Name should be set via Person constructor");
        assertEquals("Goalkeeper", player.getPosition(), "Position should be set via Player constructor");
    }
}

