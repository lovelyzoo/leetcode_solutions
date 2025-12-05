package org.lovelyzoo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SnakesAndLaddersTest {
    @DisplayName("Example 1")
    @Test
    public void testExample1() {
        int[][] board = {{-1,-1,-1,-1,-1,-1},{-1,-1,-1,-1,-1,-1},{-1,-1,-1,-1,-1,-1},{-1,35,-1,-1,13,-1},{-1,-1,-1,-1,-1,-1},{-1,15,-1,-1,-1,-1}};
        SnakesAndLadders snakesAndLadders = new SnakesAndLadders();

        assertEquals(4, snakesAndLadders.snakesAndLadders(board));
    }

    @DisplayName("Example 2")
    @Test
    public void testExample2() {
        int[][] board = {{-1,-1},{-1,3}};
        SnakesAndLadders snakesAndLadders = new SnakesAndLadders();

        assertEquals(1, snakesAndLadders.snakesAndLadders(board));
    }

    @DisplayName("Failure 1")
    @Test
    public void testFailure1() {
        int[][] board = {{-1,-1,-1}, {-1,9,8}, {-1,8,9}};
        
        SnakesAndLadders snakesAndLadders = new SnakesAndLadders();

        assertEquals(1, snakesAndLadders.snakesAndLadders(board));
    }

    @DisplayName("Failure 2")
    @Test
    public void testFailure2() {
        int[][] board = {{1,1,-1}, {1,1,1}, {-1,1,1}};

        SnakesAndLadders snakesAndLadders = new SnakesAndLadders();

        assertEquals(-1, snakesAndLadders.snakesAndLadders(board));
    }

    @DisplayName("Failure 3")
    @Test
    public void testFailure3() {
        int[][] board = {{-1,4,-1},{6,2,6},{-1,3,-1}};

        SnakesAndLadders snakesAndLadders = new SnakesAndLadders();

        assertEquals(2, snakesAndLadders.snakesAndLadders(board));
    }

    @DisplayName("Failure 4")
    @Test
    public void testFailure4() {
        int[][] board = {{-1,1,2,-1},{2,13,15,-1},{-1,10,-1,-1},{-1,6,2,8}};

        SnakesAndLadders snakesAndLadders = new SnakesAndLadders();

        assertEquals(2, snakesAndLadders.snakesAndLadders(board));
    }

    @DisplayName("Boustrephon lookup 1")
    @Test
    public void testBoustrephonLookup1() {
        int[][] board = {{7,8,9},{6,5,4},{1,2,3}};
        SnakesAndLadders snakesAndLadders = new SnakesAndLadders();
        snakesAndLadders.boardSize = 9;

        assertEquals(1, snakesAndLadders.boustrophedonLookup(board, 1));
        assertEquals(2, snakesAndLadders.boustrophedonLookup(board, 2));
        assertEquals(3, snakesAndLadders.boustrophedonLookup(board, 3));
        assertEquals(4, snakesAndLadders.boustrophedonLookup(board, 4));
        assertEquals(5, snakesAndLadders.boustrophedonLookup(board, 5));
        assertEquals(6, snakesAndLadders.boustrophedonLookup(board, 6));
        assertEquals(7, snakesAndLadders.boustrophedonLookup(board, 7));
        assertEquals(8, snakesAndLadders.boustrophedonLookup(board, 8));
        assertEquals(9, snakesAndLadders.boustrophedonLookup(board, 9));
    }



    @DisplayName("Boustrephon lookup 2")
    @Test
    public void testBoustrephonLookup2() {
        int[][] board = {{4, 3},{1,2}};
        SnakesAndLadders snakesAndLadders = new SnakesAndLadders();
        snakesAndLadders.boardSize = 4;

        assertEquals(1, snakesAndLadders.boustrophedonLookup(board, 1));
        assertEquals(2, snakesAndLadders.boustrophedonLookup(board, 2));
        assertEquals(3, snakesAndLadders.boustrophedonLookup(board, 3));
        assertEquals(4, snakesAndLadders.boustrophedonLookup(board, 4));
    }
}