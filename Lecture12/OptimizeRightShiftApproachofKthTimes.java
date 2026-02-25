package Lecture12;

import java.util.Scanner;

public class OptimizeRightShiftApproachofKthTimes {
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
        k=k%n;
        reverse(arr,0,n-1);
        reverse(arr,0,k-1);
        reverse(arr,k,n-1);
        for(int i =0;i<arr.length;i++) System.out.print(arr[i]+" ");
    }
    public static  void reverse(int [] arr, int i , int j){
        while(i<j){
            int temp = arr[i];
            arr[i]= arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
    }
}
