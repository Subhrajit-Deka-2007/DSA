package Lecture11;

import java.util.Scanner;

public class FindArrayNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" Enter the size of the array ");
        int n = sc.nextInt();
        System.out.println(" Enter "+n+" elements ");
        int [] arr = new int[n];
        for(int i =0;i<arr.length;i++)arr[i]=sc.nextInt();
        System.out.println("Enter the target ");
        n = sc.nextInt();
        for(int i =0;i<arr.length;i++){
            if(arr[i]==n) {System.out.println("Target is present ");
            return ;};
        }
    }
}
