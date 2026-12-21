// https://leetcode.com/problems/number-of-good-pairs/description/

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class NumberOfGoodPairs {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of the array :- ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter the elements of the array :- ");
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.println("Result: " + numIdenticalPairs(arr));
        sc.close();
    }

    public static int numIdenticalPairs(int[] arr){
        Map<Integer, Integer> map = new HashMap<>();
        int count = 0;
        for (int j : arr) {
            map.put(j, map.getOrDefault(j, 0) + 1);
            count += map.get(j) - 1;
        }
        return count;
    }
}
