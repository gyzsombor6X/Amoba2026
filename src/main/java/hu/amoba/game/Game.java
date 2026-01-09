package hu.amoba.game;

import hu.amoba.player.*;
import hu.amoba.util.InputUtil;

public class Game {
    public void start() {
        System.out.println("Amőba játék elindult.");
        int n = InputUtil.readInt("Sorok száma (5-25): ", 5, 25);
        int m = InputUtil.readInt("Oszlopok száma (5-"+n+"): ", 5, n);

        Board board = new Board(n, m);
        Player human = new HumanPlayer('X');
        Player ai = new ComputerPlayer('O');

        Player current = human;

        while (true) {
            board.print();
            current.makeMove(board);

            if (WinChecker.hasWon(board, current.getSymbol())) {
                board.print();
                System.out.println("Nyert: " + current.getSymbol());
                break;
            }
            current = (current == human) ? ai : human;
        }
    }
}
