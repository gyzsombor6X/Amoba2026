package hu.amoba.game;

public class WinChecker {
    public static boolean hasWon(Board b, char s) {
        int R=b.rows(), C=b.cols();
        for(int r=0;r<R;r++)
            for(int c=0;c<C;c++)
                if(check(b,s,r,c)) return true;
        return false;
    }

    private static boolean check(Board b,char s,int r,int c){
        int[][] d={{1,0},{0,1},{1,1},{1,-1}};
        for(var v:d){
            int cnt=0;
            for(int i=0;i<4;i++){
                int rr=r+v[0]*i, cc=c+v[1]*i;
                if(rr<0||cc<0||rr>=b.rows()||cc>=b.cols()) break;
                if(b.get(rr,cc)==s) cnt++; else break;
            }
            if(cnt==4) return true;
        }
        return false;
    }
}
