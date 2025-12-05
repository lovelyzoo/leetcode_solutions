package org.lovelyzoo;

import java.util.*;

public class SnakesAndLadders {
    private Map<Integer,Integer> movesSoFar;
    private Deque<Integer> BFS;
    int boardSize;

    public int  boustrophedonLookup(int[][] board, int position) {
        if (position > boardSize) {
            return -1;
        }

        int column = (position - 1) % board[0].length;
        int row = (position - 1) / board.length;

        // Invert the row
        row = board.length - 1 - row;

        // Count backwards along odd rows
        if ((board.length - row - 1) % 2 == 1) {
            column = board[0].length - column - 1;
        }

        return board[row][column];
    }

    private void addPosition(Integer position, Integer currentMovesSoFar) {
        if (position >= 0 && position <= boardSize && movesSoFar.getOrDefault(position, Integer.MAX_VALUE) > currentMovesSoFar) {
            BFS.push(position);
            movesSoFar.put(position, currentMovesSoFar);
        }
    }

    public int snakesAndLadders(int[][] board) {
        int returnValue = Integer.MAX_VALUE;
        boardSize = board.length * board[0].length;

        movesSoFar = new HashMap<>();
        BFS = new ArrayDeque<>();

        addPosition(1, 0);

        while (BFS.size() > 0) {
            Integer current = BFS.pop();
            Integer currentMovesSoFar = movesSoFar.get(current);

            if (current == boardSize && boustrophedonLookup(board, current) < 0) {
                returnValue = Math.min(returnValue, currentMovesSoFar);
            }

            for (int i=1; i <= 6; i++){
                Integer nextPostion = current + i;
                Integer jumpPosition = boustrophedonLookup(board, nextPostion);
                if (jumpPosition > 0) {
                    nextPostion = jumpPosition;
                }
                addPosition(nextPostion, currentMovesSoFar + 1);
            }

        }

        if (returnValue < Integer.MAX_VALUE) {
            return returnValue;
        }

        return -1;
    }
}