// https://leetcode.com/problems/kids-with-the-greatest-number-of-candies/

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class KidsWithTheGreatestNumberOfCandies {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the length of the array :- ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.print("Enter the elements of the array :- ");
        for(int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        System.out.print("Enter the number of extra candies :- ");
        int extra = sc.nextInt();
        System.out.println("Result: " + kidsWithCandies(arr, extra));
        sc.close();
    }

    public static List<Boolean> kidsWithCandies(int[] arr, int extraCandies){
        int max = arr[0];
        List<Boolean> list = new ArrayList<>();
        for(int i = 1; i < arr.length; i++){
            max = Math.max(max, arr[i]);
        }
        for (int j : arr) {
            if ((j + extraCandies) >= max) {
                list.add(true);
            } else {
                list.add(false);
            }
        }
        return list;
    }
}
