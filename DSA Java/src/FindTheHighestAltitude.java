// https://leetcode.com/problems/find-the-highest-altitude/description/

import java.util.Scanner;

public class FindTheHighestAltitude {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of the array :- ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter the elements of the array :- ");
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Result: " + largestAltitude(arr));
        sc.close();
    }

    public static int largestAltitude(int[] arr){
        int sum = 0;
        int maxSum = 0;
        for (int j : arr) {
            maxSum = Math.max(maxSum, sum);
            sum += j;
        }
        maxSum = Math.max(maxSum, sum);
        return maxSum;
    }
}
