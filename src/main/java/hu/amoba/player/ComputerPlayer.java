package hu.amoba.player;

import hu.amoba.game.Board;
import java.util.Random;

public class ComputerPlayer implements Player {
    private final char s;
    private final Random rnd=new Random();
    public ComputerPlayer(char s){this.s=s;}
    public char getSymbol(){return s;}

    public void makeMove(Board b){
        while(true){
            int r=rnd.nextInt(b.rows());
            int c=rnd.nextInt(b.cols());
            if(b.place(r,c,s)) break;
        }
        System.out.println("Gép lépett.");
    }
}
