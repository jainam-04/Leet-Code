// https://leetcode.com/problems/richest-customer-wealth/

import java.util.Scanner;

public class RichestCustomerWealth {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of rows :- ");
        int rows = sc.nextInt();
        System.out.print("Enter the number of columns :- ");
        int cols = sc.nextInt();
        int[][] arr = new int[rows][cols];
        for(int i = 0; i < rows; i++){
            System.out.print("Enter " + cols + " elements of the array :- ");
            for(int j = 0; j < cols; j++){
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.println("Result: " + maximumWealth(arr));
        sc.close();
    }

    public static int maximumWealth(int[][] arr){
        int maxSum = 0;
        for (int[] ints : arr) {
            int sum = 0;
            for (int anInt : ints) {
                sum += anInt;
            }
            maxSum = Math.max(maxSum, sum);
        }
        return maxSum;
    }
}
