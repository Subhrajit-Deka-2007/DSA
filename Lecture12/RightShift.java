package Lecture12;

import java.util.Scanner;

public class RightShift {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the Array");
        int n = sc.nextInt();
        int [] arr = new int[n];
        for(int i =0;i<arr.length;i++){
            arr[i]= sc.nextInt();
        }
        for(int i =n-1;i>0;){
            int temp = arr[i];
            arr[i--]=arr[i];
            arr[i]= temp;

        }
        for(int i =0;i<arr.length;i++) System.out.print(arr[i]+" ");

    }
}
