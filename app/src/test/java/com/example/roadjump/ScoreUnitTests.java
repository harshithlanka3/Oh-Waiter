package com.example.roadjump;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class ScoreUnitTests {
    private Player player;

    private Vehicle vehicle;

    @Before
    public void setup() {
        player = new Player();
    }

    @Test
    public void scoreMoveUp() {
        player.moveUp();

        assertEquals(1, player.getScore());
    }

    @Test
    public void scoreMoveUpUntilGoal() {
        for (int i = 0; i < 18; i++) {
            player.moveUp();
        }

        // Three 1-point rows, seven 2-point rows and eight 3-point rows.
        assertEquals(3 + 7 * 2 + 8 * 3, player.getScore());
    }

    @Test
    public void scoreMoveUpAndGoal() {
        for (int i = 0; i < 30; i++) {
            player.moveUp();
        }

        assertEquals(41 + 11 + 5, player.getScore());
    }

    @Test
    public void scoreMoveLeftAndUpUntilGoal() {
        // The goal covers the center and one adjacent tile on either side.
        player.moveLeft();
        player.moveLeft();
        for (int i = 0; i < 30; i++) {
            player.moveUp();
        }

        assertEquals(41 + 11, player.getScore());
    }

    @Test
    public void scoreMoveRightAndUpUntilGoal() {
        // The goal covers the center and one adjacent tile on either side.
        player.moveRight();
        player.moveRight();
        for (int i = 0; i < 30; i++) {
            player.moveUp();
        }

        assertEquals(41 + 11, player.getScore());
    }

    @Test
    public void scoreMoveRight() {
        for (int i = 0; i < 10; i++) {
            player.moveRight();
        }

        assertEquals(0, player.getScore());
    }

    @Test
    public void scoreMoveLeft() {
        for (int i = 0; i < 10; i++) {
            player.moveLeft();
        }

        assertEquals(0, player.getScore());
    }

    @Test
    public void scoreLossDoubleChef() {
        vehicle = new Vehicle(176, 88, 344, 1);
        player = new Player(540, 1672);
        player.setRow(1);
        player.setScore(2);
        // Stop after one screen width even if collision detection regresses.
        for (int i = 0; i < player.getScreenWidth() && player.getRow() == 1; i++) {
            vehicle.moveRight(2, player);
        }
        assertEquals(1, player.getScore());
    }

    @Test
    public void scoreLossRumya() {
        vehicle = new Vehicle(264, 88, 256, 1);
        player = new Player(540, 1672);
        player.setRow(1);
        player.setScore(2);
        // Stop after one screen width even if collision detection regresses.
        for (int i = 0; i < player.getScreenWidth() && player.getRow() == 1; i++) {
            vehicle.moveRight(2, player);
        }
        assertEquals(1, player.getScore());
    }

    @Test
    public void scoreLossSeen() {
        vehicle = new Vehicle(88, 88, 344, 1);
        player = new Player(540, 1672);
        player.setRow(1);
        player.setScore(2);
        // Stop after one screen width even if collision detection regresses.
        for (int i = 0; i < player.getScreenWidth() && player.getRow() == 1; i++) {
            vehicle.moveRight(2, player);
        }
        assertEquals(1, player.getScore());
    }

    @Test
    public void scoreLossPosReset() {
        vehicle = new Vehicle(176, 88, 344, 1);
        player = new Player(540, 1672);
        player.setRow(1);
        player.setScore(2);
        // Stop after one screen width even if collision detection regresses.
        for (int i = 0; i < player.getScreenWidth() && player.getRow() == 1; i++) {
            vehicle.moveRight(2, player);
        }
        assertEquals(1760, player.getyCoord());
        assertEquals(540, player.getxCoord());
    }
}
