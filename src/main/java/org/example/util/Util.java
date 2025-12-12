package org.example.util;

import java.util.Scanner;



public class Util {
    public static String currentUserid ;

    public static String getStr(String text) {
        System.out.println(text + ": ");
        return new Scanner(System.in).nextLine();
    }

   public static int getInt(String text) {
        System.out.println(text + ": ");
        return new Scanner(System.in).nextInt();
    }
}
