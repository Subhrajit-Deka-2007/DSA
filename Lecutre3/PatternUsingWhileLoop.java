package Lecutre3;

import java.util.Scanner;

public class PatternUsingWhileLoop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of the rows ");
        int r = sc.nextInt();
        System.out.println("Enter the number of columns ");
        int c = sc.nextInt();
        int i,j;
        i=0;
        while(++i<=r){
            j=0;
            while(j++<c) System.out.print("*");
            System.out.println();
        }
    }
}
