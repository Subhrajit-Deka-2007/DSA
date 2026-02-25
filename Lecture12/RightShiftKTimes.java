package Lecture12;

import java.util.Scanner;

public class RightShiftKTimes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" Enter the size of the array");
        int n = sc.nextInt();
        System.out.println("Enter the value of k ");
        int k = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        for (int j = 0; j < k; j++) {

            for ( int i = n - 1; i > 0; ) {
                int temp = arr[i];
                arr[i--] = arr[i];
                arr[i] = temp;

            }

        }
        for(int i =0;i<arr.length;i++) System.out.print(arr[i]+" ");
    }
}
