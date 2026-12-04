// https://leetcode.com/problems/shuffle-the-array/

import java.util.Arrays;
import java.util.Scanner;

public class ShuffleTheArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of the array :- ");
        int n = sc.nextInt();
        int[] arr = new int[n * 2];
        System.out.print("Enter the elements of the array :- ");
        for(int i = 0; i < arr.length; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Result: " + Arrays.toString(shuffle(arr, n)));
        sc.close();
    }

    public static int[] shuffle(int[] arr, int n){
        int[] nums = new int[arr.length];
        for(int i = 0; i < n; i++){
            nums[2 * i] = arr[i];
            nums[2 * i + 1] = arr[i + n];
        }
        return nums;
    }
}
