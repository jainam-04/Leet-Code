// https://leetcode.com/problems/cells-with-odd-values-in-a-matrix/description/

import java.util.Scanner;

public class CellsWithOddValuesInAMatrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of rows :- ");
        int m = sc.nextInt();
        System.out.print("Enter the number of columns :- ");
        int n = sc.nextInt();
        System.out.print("Enter the number of rows for indices matrix :- ");
        int rows = sc.nextInt();
        System.out.print("Enter the number of columns for indices matrix :- ");
        int cols = sc.nextInt();
        int[][] arr = new int[rows][cols];
        for(int i = 0; i < rows; i++){
            System.out.print("Enter the indices :- ");
            for(int j = 0; j < cols; j++){
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.println("Result: " + oddCells(m, n, arr));
        sc.close();
    }

    public static int oddCells(int m, int n, int[][] indices){
        int count = 0;
        int[] rows = new int[m];
        int[] cols = new int[n];
        for(int[] index : indices){
            rows[index[0]]++;
            cols[index[1]]++;
        }
        for(int k = 0; k < m * n; k++){
            int i = k / n;
            int j = k % n;
            if((rows[i] + cols[j]) % 2 != 0){
                count++;
            }
        }
        return count;
    }
}
