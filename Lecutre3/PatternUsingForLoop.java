package Lecutre3;

import java.util.Scanner;

public class PatternUsingForLoop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of rows ");
        int r = sc.nextInt();
        System.out.println("Enter the number of columns ");
        int c = sc.nextInt();
        for(int i =0;i++<r;){
            for(int j =0;j++<c;) System.out.print("*");
            System.out.println();
        }
    }
}
