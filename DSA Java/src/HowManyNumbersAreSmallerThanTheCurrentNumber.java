// https://leetcode.com/problems/how-many-numbers-are-smaller-than-the-current-number/

import java.util.Arrays;
import java.util.Scanner;

public class HowManyNumbersAreSmallerThanTheCurrentNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of the array :- ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter the elements of the array :- ");
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Result: " + Arrays.toString(smallerNumbersThanCurrent(arr)));
        sc.close();
    }

    public static int[] smallerNumbersThanCurrent(int[] arr){
        int[] nums = new int[arr.length];
        for(int i = 0; i < arr.length; i++){
            int count = 0;
            for(int j = 0; j < arr.length; j++){
                if((i != j) && (arr[j] < arr[i])){
                    count++;
                }
            }
            nums[i] = count;
        }
        return nums;
    }
}
