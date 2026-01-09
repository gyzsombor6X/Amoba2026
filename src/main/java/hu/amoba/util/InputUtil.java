package hu.amoba.util;

import java.util.Scanner;

public class InputUtil {
    private static final Scanner sc=new Scanner(System.in);

    public static int readInt(String msg,int min,int max){
        while(true){
            System.out.print(msg);
            int v=sc.nextInt(); sc.nextLine();
            if(v>=min&&v<=max) return v;
        }
    }
    public static String read(String msg){
        System.out.print(msg);
        return sc.nextLine();
    }
}
