package hu.amoba.player;
import hu.amoba.game.Board;
public interface Player {
    void makeMove(Board b);
    char getSymbol();
}
