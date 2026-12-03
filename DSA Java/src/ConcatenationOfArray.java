// https://leetcode.com/problems/concatenation-of-array/

import java.util.Arrays;
import java.util.Scanner;

public class ConcatenationOfArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of the array :- ");
        int n = sc.nextInt();
        System.out.print("Enter the elements of the array :- ");
        int[] arr = new int[n];
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Result: " + Arrays.toString(getConcatenation(arr)));
        sc.close();
    }

    public static int[] getConcatenation(int[] arr){
        int[] nums = new int[arr.length * 2];
        for(int i = 0; i < nums.length; i++){
            nums[i] = arr[i % arr.length];
        }
        return nums;
    }
}
