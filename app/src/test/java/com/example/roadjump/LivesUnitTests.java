package com.example.roadjump;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class LivesUnitTests {
    private Player player;

    private Vehicle vehicle;

    @Before
    public void setup() {
        player = new Player();
    }

    @Test
    public void lowestDiff() {
        vehicle = new Vehicle(264, 88, 256,  1);
        player = new Player(540, 1672);
        player.setDifficulty(0);
        player.setRow(1);
        player.setScore(2);
        // Stop after one screen width even if collision detection regresses.
        for (int i = 0; i < player.getScreenWidth() && player.getRow() == 1; i++) {
            vehicle.moveRight(2, player);
        }
        assertEquals(1, player.getDifficulty());
    }

    @Test
    public void midDiff() {
        vehicle = new Vehicle(264, 88, 256,  1);
        player = new Player(540, 1672);
        player.setRow(1);
        player.setDifficulty(1);
        player.setScore(2);
        // Stop after one screen width even if collision detection regresses.
        for (int i = 0; i < player.getScreenWidth() && player.getRow() == 1; i++) {
            vehicle.moveRight(2, player);
        }
        assertEquals(2, player.getDifficulty());
    }

    @Test
    public void highDiff() {
        vehicle = new Vehicle(264, 88, 256,  1);
        player = new Player(540, 1672);
        player.setRow(1);
        player.setDifficulty(2);
        player.setScore(2);
        // Stop after one screen width even if collision detection regresses.
        for (int i = 0; i < player.getScreenWidth() && player.getRow() == 1; i++) {
            vehicle.moveRight(2, player);
        }
        assertEquals(3, player.getDifficulty()); // GameView ends the round at 3.
    }
}
