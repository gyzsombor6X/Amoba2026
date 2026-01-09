package hu.amoba.game;

import java.util.Arrays;

public class Board {
    private final char[][] grid;

    public Board(int r, int c) {
        grid = new char[r][c];
        for (char[] row : grid) Arrays.fill(row, '.');
    }

    public boolean place(int r, int c, char s) {
        if (grid[r][c] != '.') return false;
        grid[r][c] = s;
        return true;
    }

    public char get(int r, int c) { return grid[r][c]; }
    public int rows() { return grid.length; }
    public int cols() { return grid[0].length; }

    public void print() {
        System.out.print("  ");
        for (int c = 0; c < cols(); c++)
            System.out.print((char)('A'+c)+" ");
        System.out.println();
        for (int r = 0; r < rows(); r++) {
            System.out.print((r+1)+" ");
            for (int c = 0; c < cols(); c++)
                System.out.print(grid[r][c]+" ");
            System.out.println();
        }
    }
}
