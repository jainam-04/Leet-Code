// https://leetcode.com/problems/build-array-from-permutation/

import java.util.Arrays;
import java.util.Scanner;

public class BuildArrayFromPermutation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of the array :- ");
        int n = sc.nextInt();
        System.out.print("Enter elements of the array :- ");
        int[] arr = new int[n];
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Result: " + Arrays.toString(buildArray(arr)));
        sc.close();
    }

    public static int[] buildArray(int[] arr){
        int[] nums = new int[arr.length];
        for(int i = 0; i < nums.length; i++){
            nums[i] = arr[arr[i]];
        }
        return nums;
    }
}
