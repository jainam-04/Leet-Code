// https://leetcode.com/problems/find-numbers-with-even-number-of-digits/description/

import java.util.Scanner;

public class FindNumbersWithEvenNumberOfDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of the array :- ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter the elements of the array :- ");
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Result: " + findNumbers(arr));
        sc.close();
    }

    public static int findNumbers(int[] nums){
        int count = 0;
        for (int num : nums) {
            if ((int) (Math.log10(num) + 1) % 2 == 0) {
                count++;
            }
        }
        return count;
    }
}
