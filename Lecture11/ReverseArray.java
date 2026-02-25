package Lecture11;

import java.util.Scanner;

public class ReverseArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of the array ");
        int n = sc.nextInt();
        int [] arr = new int[n];
        System.out.println("Enter "+n+" elements ");
        for(int i =0;i<arr.length;i++) arr[i]= sc.nextInt();
        for(int i=0,j=arr.length-1;i<j;i++,j--){
            swap(arr,i,j);
        }
        for(int i =0;i<arr.length;i++) System.out.print(arr[i]+" ");
    }
    public static void swap(int [] arr, int i , int j ){
        arr[i]=arr[i]^arr[j];
        arr[j]= arr[i]^arr[j];
        arr[i]= arr[i]^arr[j];
    }


}
