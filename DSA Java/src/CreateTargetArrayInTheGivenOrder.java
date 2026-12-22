// https://leetcode.com/problems/create-target-array-in-the-given-order/description/

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class CreateTargetArrayInTheGivenOrder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of the array :- ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter the elements of the array :- ");
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        int[] target = new int[n];
        System.out.print("Enter the indexes of the target array :- ");
        for(int i = 0; i < n; i++){
            target[i] = sc.nextInt();
        }
        System.out.println("Result: " + Arrays.toString(createTargetArray(arr, target)));
        sc.close();
    }

    public static int[] createTargetArray(int[] arr, int[] target){
        List<Integer> list = new ArrayList<>();
        for(int i = 0; i < arr.length; i++){
            list.add(target[i], arr[i]);
        }
        int[] nums = new int[list.size()];
        for(int i = 0; i < list.size(); i++){
            nums[i] = list.get(i);
        }
        return nums;
    }
}
