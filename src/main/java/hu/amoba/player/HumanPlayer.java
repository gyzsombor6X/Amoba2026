package hu.amoba.player;

import hu.amoba.game.Board;
import hu.amoba.util.InputUtil;

public class HumanPlayer implements Player {
    private final char s;
    public HumanPlayer(char s){this.s=s;}
    public char getSymbol(){return s;}

    public void makeMove(Board b){
        while(true){
            String in=InputUtil.read("Lépés (pl A1): ");
            int c=in.toUpperCase().charAt(0)-'A';
            int r=Integer.parseInt(in.substring(1))-1;
            if(b.place(r,c,s)) break;
            System.out.println("Érvénytelen lépés!");
        }
    }
}
