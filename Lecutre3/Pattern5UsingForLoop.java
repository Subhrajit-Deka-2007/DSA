package Lecutre3;

import java.util.Scanner;

public class Pattern5UsingForLoop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the rows ");
        int r = sc.nextInt();
        System.out.println("Enter the columns ");
        int c = sc.nextInt();
        for(int i =0;i++<r;){
            for(int j =0;j++<c;) {
                if (i - 1 == 0 || j - 1 == 0 || i == r  || j == c ) System.out.print("*");
                else System.out.print(" ");
            }
            System.out.println();
        }
    }
}
