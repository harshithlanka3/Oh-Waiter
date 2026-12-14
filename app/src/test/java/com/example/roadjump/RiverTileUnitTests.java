package com.example.roadjump;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class RiverTileUnitTests {
    private Player player;
    private Plate plate;

    @Before
    public void setup() {
        player = new Player();
        for (int i = 0; i < 6; i++) {
            player.moveUp();
        }
        // GameView advances the plate after the player enters row six.
        plate = new Plate(264, 88, 0, 6);
    }

    @Test
    public void riverLossPoints() {
        int score = player.getScore();
        plate.moveRight(4, player);
        assertEquals(score - score / 2, player.getScore());
        assertEquals(1, player.getDifficulty());
    }

    @Test
    public void riverResetPos() {
        player.moveLeft();
        plate.moveRight(4, player);
        assertEquals(0, player.getRow());
        assertEquals(0, player.getCol());
        assertEquals(1760, player.getyCoord());
        assertEquals(540, player.getxCoord());
    }

    @Test
    public void riverSafety() {
        int score = player.getScore();
        Plate underPlayer = new Plate(264, 88, 400, 6);
        underPlayer.moveRight(4, player);
        assertEquals(score, player.getScore());
        assertEquals(544, player.getxCoord());
        assertEquals(6, player.getRow());
        assertEquals(0, player.getDifficulty());
    }
}
