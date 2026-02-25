package Lecture2;

public class SumOfEvenNumbers {
    public static void main(String[] args) {
        int x =1000;
        int sum =0;
        for(int i = 1;i<=x;i++) sum+=++i;
        System.out.println(sum);
    }
}
