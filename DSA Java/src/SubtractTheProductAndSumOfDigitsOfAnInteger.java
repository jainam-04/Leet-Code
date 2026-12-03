// https://leetcode.com/problems/subtract-the-product-and-sum-of-digits-of-an-integer/

import java.util.Scanner;

public class SubtractTheProductAndSumOfDigitsOfAnInteger {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number :- ");
        int num = sc.nextInt();
        System.out.println("Result: " + subtractProductAndSum(num));
        sc.close();
    }

    public static int subtractProductAndSum(int num){
        int sum = 0;
        int product = 1;
        while(num > 0){
            int rem = num % 10;
            sum += rem;
            product *= rem;
            num /= 10;
        }
        return product - sum;
    }
}
